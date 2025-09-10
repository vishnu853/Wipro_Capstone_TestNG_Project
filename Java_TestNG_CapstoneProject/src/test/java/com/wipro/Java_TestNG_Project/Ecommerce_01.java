package com.wipro.Java_TestNG_Project;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Ecommerce_01 
{
	@Test(priority = 1,groups = "sanity")
	public void signup() throws InterruptedException
	{
		FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);

		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		// For SignUp of Webpage
		WebElement signupElement= driver.findElement(By.xpath("//a[@id='signin2']"));
		signupElement.click();
		
		Thread.sleep(2000);
		
		//user enters username
		WebElement username=driver.findElement(By.xpath("//input[@id='sign-username']"));
		username.sendKeys("1wa86dq21q1dw");
		
		Thread.sleep(1000);
		
		//user enters password
		WebElement password=driver.findElement(By.xpath("//input[@id='sign-password']"));
		password.sendKeys("vishnu@123");
		
		Thread.sleep(1000);
		
		//user clicks on sign up button
		WebElement signup2= driver.findElement(By.xpath("//button[@onclick='register()']"));
		signup2.click();
		
		Thread.sleep(2000);
		
		//for alert
		Alert alt01=driver.switchTo().alert();
		Thread.sleep(2000);
		
		alt01.accept();	
		
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	@Test(priority = 2,groups="Regression")
	public void login() throws InterruptedException
	{
		FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);

		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//For Login of webpage
		WebElement login=driver.findElement(By.xpath("//a[@id='login2']"));
		login.click();
		Thread.sleep(2000);
		
		//user enters username
		WebElement username2=driver.findElement(By.xpath("//input[@id='loginusername']"));
		username2.sendKeys("vishnuapathi02");
		Thread.sleep(2000);
		
		//user enters password
		WebElement password2=driver.findElement(By.xpath("//input[@id='loginpassword']"));
		password2.sendKeys("vishnu@123");
		Thread.sleep(2000);
		
		//user clicks on Login Button
		WebElement loginElement=driver.findElement(By.xpath("//button[@onclick='logIn()']"));
		loginElement.click();
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	@Test(priority = 3,groups="Regression")
	public void cart() throws InterruptedException
	{	
		FirefoxOptions firefoxOptions=new FirefoxOptions();
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(firefoxOptions);
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//User click on contact button
		WebElement contact=driver.findElement(By.xpath("//a[normalize-space()='Contact']"));
		contact.click();
		Thread.sleep(2000);
		
		//user enters contact email
		WebElement contactemail=driver.findElement(By.xpath("//input[@id='recipient-email']"));
		contactemail.sendKeys("v@gmail.com");
		Thread.sleep(1000);
		
		//user enters contact name
		WebElement contactname=driver.findElement(By.xpath("//input[@id='recipient-name']"));
		contactname.sendKeys("Vishnu");
		Thread.sleep(1000);
		
		//user enters message
		WebElement message=driver.findElement(By.xpath("//textarea[@id='message-text']"));
		message.sendKeys("Please add quantity in Cart");
		Thread.sleep(1000);
		
		//user clicks on button called send message
		WebElement sendmessage=driver.findElement(By.xpath("//button[@onclick='send()']"));
		sendmessage.click();
		Thread.sleep(2000);
		
		// For alert
		Alert alt02=driver.switchTo().alert();
		Thread.sleep(2000);
		alt02.accept();
		Thread.sleep(1500);
		
		// User clicks on About US Page
		WebElement aboutus=driver.findElement(By.xpath("//a[@data-target='#videoModal']"));
		aboutus.click();
		Thread.sleep(2000);
		
		//User clicks on close
		WebElement closeElement=driver.findElement(By.xpath("//div[@id='videoModal']//button[@type='button'][normalize-space()='Close']"));
		closeElement.click();
		Thread.sleep(1500);
		
		//Categories
		//For phones
		WebElement phones=driver.findElement(By.xpath("//div[@id='contcont']//a[2]"));
		phones.click();
		Thread.sleep(1000);
		
		//Selects phone called Samsung s6
		WebElement phone1=driver.findElement(By.xpath("//a[normalize-space()='Samsung galaxy s6']"));
		phone1.click();
		Thread.sleep(1000);

		//user add to cart
		WebElement addcart=driver.findElement(By.xpath("//a[@onclick='addToCart(1)']"));
		addcart.click();
		Thread.sleep(2000);
		
		// alert
		Alert alt03=driver.switchTo().alert();
		alt03.accept();
		Thread.sleep(2000);
		
		WebElement home01=driver.findElement(By.xpath("//li[@class='nav-item active']//a[@class='nav-link']"));
		home01.click();
		Thread.sleep(2000);
		
		//for adding 2nd phone item to cart(Nexus-6)
		WebElement	phone2=driver.findElement(By.xpath("//a[normalize-space()='Nexus 6']"));
		phone2.click();
		Thread.sleep(2000);
		
		//user add to cart
		WebElement addcart01=driver.findElement(By.xpath("//a[@class='btn btn-success btn-lg']"));
		addcart01.click();
		Thread.sleep(2000);
		
		// alert
		Alert alt04=driver.switchTo().alert();
		alt04.accept();
		Thread.sleep(2000);
		
		//User goes back to home page to add items
		WebElement home00=driver.findElement(By.xpath("//li[@class='nav-item active']//a[@class='nav-link']"));
		home00.click();
		Thread.sleep(2000);
		
		//for adding laptop to cart
		WebElement laptop=driver.findElement(By.xpath("//a[3]"));
		laptop.click();
		Thread.sleep(2000);
		
		//User selects macbook
		WebElement macbook=driver.findElement(By.xpath("//a[normalize-space()='MacBook air']"));
		macbook.click();
		Thread.sleep(1000);
		
		//User addthe item to cart
		WebElement addcart02=driver.findElement(By.xpath("//a[@onclick='addToCart(11)']"));
		addcart02.click();
		Thread.sleep(2000);
		
		//alert
		Alert alt05=driver.switchTo().alert();
		alt05.accept();
		Thread.sleep(2000);
		
		//User goes back to home page to add items
		WebElement home02=driver.findElement(By.xpath("//li[@class='nav-item active']//a[@class='nav-link']"));
		home02.click();
		Thread.sleep(1000);
		
		//user clicks on monitors
		WebElement monitors=driver.findElement(By.xpath("//a[4]"));
		monitors.click();
		Thread.sleep(2000);
		
		//user select monitor called (Apple monitor 24)
		WebElement monitor1=driver.findElement(By.xpath("//a[normalize-space()='Apple monitor 24']"));
		monitor1.click();
		Thread.sleep(1500);
		
		//user added the item to cart
		WebElement addcart03=driver.findElement(By.xpath("//a[@onclick='addToCart(10)']"));
		addcart03.click();
		Thread.sleep(2000);
		
		//alert
		Alert alt06=driver.switchTo().alert();
		alt06.accept();
		Thread.sleep(2000);
		
		//user clicks on cart to see added items in cart
		WebElement cart=driver.findElement(By.xpath("//a[normalize-space()='Cart']"));
		cart.click();
		Thread.sleep(1500);
		
		//Delete item on the cart
//		WebElement deleteElement=driver.findElement(By.xpath("//tbody/tr[1]/td[4]/a[1]"));
//		deleteElement.click();
//		Thread.sleep(1500);
		
		//User clicks on Place Order button to place the order 
		WebElement placeorder=driver.findElement(By.xpath("//button[normalize-space()='Place Order']"));
		placeorder.click();
		Thread.sleep(2000);
		
		//User should enter all the details
		
		//User add name 
		WebElement name=driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("Vishnu Vardhan");
		Thread.sleep(2000);
		
		//User added country
		WebElement country=driver.findElement(By.xpath("//input[@id='country']"));
		country.sendKeys("India");
		Thread.sleep(2000);
		
		//user added city
		WebElement city=driver.findElement(By.xpath("//input[@id='city']"));
		city.sendKeys("Kurnool");
		Thread.sleep(2000);
		
		//user added Credit card Number
		WebElement creditcard=driver.findElement(By.xpath("//input[@id='card']"));
		creditcard.sendKeys("94637449278");
		Thread.sleep(2000);
		
		//User added month
		WebElement month=driver.findElement(By.xpath("//input[@id='month']"));
		month.sendKeys("September");
		Thread.sleep(2000);
		
		//user added year 
		WebElement year=driver.findElement(By.xpath("//input[@id='year']"));
		year.sendKeys("2025");
		Thread.sleep(2000);
		
		//User clicks on purchase button
		WebElement purchase=driver.findElement(By.xpath("//button[@onclick='purchaseOrder()']"));
		purchase.click();
		Thread.sleep(2000);
		
		//user gets message "Your order is successful"
		WebElement successful=driver.findElement(By.xpath("//button[@tabindex='1']"));
		successful.click();
		Thread.sleep(2000);
		
		//User Clicks on logout
//		WebElement logout=driver.findElement(By.xpath("//a[@id='logout2']"));
//		logout.click();
//		Thread.sleep(2000);
		
		driver.quit();
		
	}
}
