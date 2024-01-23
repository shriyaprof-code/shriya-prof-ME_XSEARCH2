
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import javax.xml.xpath.XPath;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.wikipedia.org");
        String title = driver.getTitle();
        if (driver.getCurrentUrl().contains("wikipedia")) {
            System.out.println("the URL contain the expected title wikipedia");
        }

        System.out.println("the title of the page is" + title);

        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.wikipedia.org");
        Thread.sleep(2000);
        WebElement header= driver.findElement(By.xpath("//span[@class='central-textlogo__image sprite svg-Wikipedia_wordmark']"));
        String headerText=header.getText();
        System.out.println(headerText);
        if(headerText.contains("Wikipedia")){
            System.out.println("Header text is 'Wikipedia'");
        }else{
            System.out.println("Header text is not 'Wikipedia'");
        }

        WebElement termsElement= driver.findElement(By.xpath("//a[text()='Terms of Use']"));
        String termsText=termsElement.getText();
        System.out.println(termsText);
        if(termsText.contains("Terms of Use")){
            System.out.println("footer link contains 'Terms of Use'");
        }
        else{
            System.out.println("footer link does not contain 'Terms of Use'");
        }

        Thread.sleep(2000);
        WebElement privacyElement=driver.findElement(By.xpath("//a[text()='Privacy Policy']"));
        String privacyText=privacyElement.getText();
        System.out.println(privacyText);
        if(privacyText.contains("Privacy Policy")){
            System.out.println("footer link contains 'Privacy Policy'");
        }else{
            System.out.println("footer link contains 'Privacy Policy'");
        }
        // String currentUrl=driver.getCurrentUrl();
        // if(currentUrl.equals("https://meta.m.wikimedia.org/wiki/Terms_of_use")){
        //     System.out.println("footer link contains 'Terms of Use'");
        // }else{
        //     System.out.println("footer link does not contain 'Terms of Use'");
        // }

        // WebElement privacyElement= driver.findElement(By.xpath("//a[text()='Terms of Use']"));
        // privacyElement.click();
        // String currentUrl=driver.getCurrentUrl();
        // if(currentUrl.equals("https://meta.m.wikimedia.org/wiki/Terms_of_use")){
        //     System.out.println("footer link contains 'Terms of Use'");
        // }else{
        //     System.out.println("footer link does not contain 'Terms of Use'");
        // }

        Thread.sleep(2000);
        System.out.println("End Test case: testCase02");
    }

    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.wikipedia.org");
        Thread.sleep(2000);
        WebElement searchbar = driver.findElement(By.xpath("//input[@id='searchInput']"));
        searchbar.sendKeys("apple");
        Thread.sleep(1000);
        WebElement serachList=driver.findElement(By.xpath("//h3[text()=' Inc.']"));
        serachList.click();
        Thread.sleep(2000);
        WebElement searchName=driver.findElement(By.xpath("//a[text()='Steve Jobs']"));
        String founderName=searchName.getText();
        System.out.println(founderName);
        if(founderName.contains("Steve Jobs")){
            System.out.println("'Steve Jobs' is listed as a founder");
        }else{
            System.out.println("Steve Jobs' is not listed as a founder");
        }
        Thread.sleep(2000);
        System.out.println("End Test case: testCase03");
    }

    public void testCase04() throws InterruptedException {
        System.out.println("Start Test case: testCase04");
        driver.get("https://www.wikipedia.org");
        Thread.sleep(2000);
        WebElement searchbar = driver.findElement(By.xpath("//input[@id='searchInput']"));
        searchbar.sendKeys("microsoft");
        Thread.sleep(1000);
        WebElement serachList=driver.findElement(By.xpath("//em[text()='Microsoft']"));
        serachList.click();
        Thread.sleep(2000);
        WebElement searchName=driver.findElement(By.xpath("//a[text()='Bill Gates']"));
        String founderName=searchName.getText();
        System.out.println(founderName);
        if(founderName.contains("Bill Gates")){
            System.out.println("'Bill Gates' is listed as a founder");
        }else{
            System.out.println("Bill Gates' is not listed as a founder");
        }
        searchName.click();
        Thread.sleep(2000);
        String currentUrl=driver.getCurrentUrl();
        if(currentUrl.contains("Bill_Gates")){
            System.out.println("opened URL contains 'Bill Gates'");
        }else{
            System.out.println("opened URL does not contain 'Bill Gates'");
        }
        Thread.sleep(2000);
        System.out.println("End Test case: testCase04");
    }

    public void testCase05() throws InterruptedException {
        System.out.println("Start Test case: testCase05");
        driver.get("https://en.wikipedia.org/");
        Thread.sleep(2000);
        WebElement menu=driver.findElement(By.xpath("//input[@id='vector-main-menu-dropdown-checkbox']"));
        menu.click();
        Thread.sleep(1000);
        WebElement mainMenu=driver.findElement(By.xpath("//button[text()='move to sidebar']"));
        mainMenu.click();
        Thread.sleep(1000);
        WebElement aboutMenu=driver.findElement(By.xpath("//a[text()='About Wikipedia']"));
        aboutMenu.click();
        Thread.sleep(2000);
        String currentUrl=driver.getCurrentUrl();
        if(currentUrl.contains("About")){
            System.out.println("opened URL contains 'About'");
        }else{
            System.out.println("opened URL does not contain 'About'");
        }
       
        Thread.sleep(2000);
        System.out.println("End Test case: testCase05");
    }
}




