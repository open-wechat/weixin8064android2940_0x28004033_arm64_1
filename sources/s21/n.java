package s21;

/* loaded from: classes8.dex */
public class n extends f {
    public n(String str, String str2) {
        super(str, "");
        this.f351482a = e.SUBSCRIBE;
        c("Nt", "upnp:event");
        c("Timeout", "Second-10800");
        c("Callback", "<" + str2 + ">");
    }

    @Override // s21.d
    public String a() {
        return "";
    }

    @Override // s21.f
    public String b() {
        return "SUBSCRIBE";
    }
}
