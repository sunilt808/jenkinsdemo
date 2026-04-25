package demo;
import org.testng.Assert;

import org.testng.annotations.Test;

public class TestResult{
	
	@Test
	public void testpass(){
		Assert.assertEquals(Result.display(55),"pass");
		}
	
	@Test
	public void testfail() {
		Assert.assertEquals(Result.display(35),"fail");
	}
	
	@Test
	public void testinvalid() {
		Assert.assertEquals(Result.display(105),"invalid");
	}
}