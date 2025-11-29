import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Restassureddemo {

    @Test
    public void printResponseTime() {
        String apiUrl = "https://api.agify.io/?name=michael";

        Response response = RestAssured.get(apiUrl);
        System.out.println("Response time: " + response.time() + " ms");
    }

    @Test
    public void printResponseTimeAnotherCall() {
        String apiUrl = "https://api.agify.io/?name=sophia";
        Response response = RestAssured.get(apiUrl);
        System.out.println("Response time: " + response.time() + " ms");
    }
}