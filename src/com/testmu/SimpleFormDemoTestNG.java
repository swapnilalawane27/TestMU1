package com.testmu;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SimpleFormDemoTestNG {
	WebDriver driver;

	@Test
	public void testExample() {
		Assert.assertTrue(true, "This test always passes");
	}

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.testmuai.com/selenium-playground/");
	}

	@Test
	public void testSimpleFormDemo() throws InterruptedException {
		driver.findElement(By.linkText("Simple Form Demo")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("simple-form-demo"));

		String Expectedurl = driver.getCurrentUrl();
		String Actualurl = "simple-form-demo";

		if (Expectedurl.contains(Actualurl)) {
			System.out.println("URL matched");
		} else {
			System.out.println("URL does not matched!");
		}

		String message = "Welcome to LambdaTest.";
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement mess_send = wait1.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//div/input[@class='border border-gray-550 w-full h-35 rounded px-10']")
		));
		mess_send.sendKeys(message);
		Thread.sleep(1000);
		WebElement button = driver.findElement(By.xpath(
				"//button[text()='Get Checked Value']"));
		button.click();

		WebElement your_mess = driver
				.findElement(By.xpath("//div[@class='w-4/12 smtablet:w-full rigth-input']/div/p[1]"));
		String print_mess = your_mess.getText();

		if (print_mess.contains(message)) {
			System.out.println("Message is matched");
		} else {
			System.out.println("Message is not matched!");
		}

	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
