package org.example;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ExampleTest {

    @BeforeClass
    public void beforeClass() {
        System.out.println("`@BeforeClass` - Runs before all tests in the class.");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("`@AfterClass` - Runs after all tests in the class.");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("`@BeforeMethod` - Runs before each test.");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("`@AfterMethod` - Runs after each test.");
    }

    @Test
    public void test1() {
        System.out.println("Test 1 is running.");
    }

    // ------------------- ParameterizedTestExample
    @Test
    @Parameters({"num1", "num2"})
//    public void testAddition(int num1, int num2) {
    public void testAddition(@Optional("10") int num1, // Default value: 10
                             @Optional("20") int num2  // Default value: 20
    ) {
        int result = num1 + num2;
        System.out.printf("Sum of %d and %d is %d\n", num1, num2, result);
        assert result > 0 : "The result should be positive.";
    }

    // -------------------  Data Providers
    @DataProvider(name = "addNumbers")
    public Object[][] provideNumbers() {
        return new Object[][]{
                {5, 3, 8},
                {10, 2, 12},
                {9, 6, 15}
        };
    }

    @Test(dataProvider = "addNumbers")
    public void testAddition(int num1, int num2, int expectedResult) {
        int actualResult = num1 + num2;
        System.out.printf("%d + %d = %d\n", num1, num2, actualResult);
        assert actualResult == expectedResult : "Addition result is incorrect!";
    }

    // ------------------- Test Dependencies
    @Test
    public void initialize() {
        System.out.println("Initialization step.");
    }

    @Test(dependsOnMethods = "initialize")
    public void testLogic() {
        System.out.println("Running logic that depends on initialization.");
    }

    // ------------------- Grouping Tests
    @Test(groups = {"smoke"})
    public void smokeTest1() {
        System.out.println("Smoke Test 1");
    }

// ------------------- Parallel Execution

    // ------------------- Exception Testing
    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        int result = 1 / 0; // This will throw ArithmeticException
    }
}
