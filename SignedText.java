public class SignedText {
    private String firstN;
    private String lastN;
    public SignedText(String f, String l) {
        firstN = f;
        lastN = l;
    }
    public String getSignature() {
        if (firstN.length() ==  0) return lastN;
        else return firstN.substring(0,1) + "-" + lastN.substring()
    }
}