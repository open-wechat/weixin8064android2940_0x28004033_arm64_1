package s21;

/* loaded from: classes8.dex */
public class j extends f {

    /* renamed from: f, reason: collision with root package name */
    public final String f351488f;

    public j(String str, String str2, String str3) {
        super(str, str2);
        this.f351488f = str3;
        c("SOAPACTION", "\"" + str2 + "#" + this.f351483b + "\"");
        d();
    }

    @Override // s21.d
    public String a() {
        StringBuilder sb6 = new StringBuilder("<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"yes\"?><s:Envelope s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\" xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body>");
        StringBuilder sb7 = new StringBuilder("<u:");
        String str = this.f351483b;
        sb7.append(str);
        sb7.append(" xmlns:u=\"");
        sb7.append(this.f351485d);
        sb7.append("\">\n <InstanceID>0</InstanceID>\n <Unit>REL_TIME</Unit>\n <Target>");
        sb7.append(this.f351488f);
        sb7.append("</Target>\n</u:");
        sb7.append(str);
        sb7.append(">\n");
        sb6.append(sb7.toString());
        sb6.append("</s:Body></s:Envelope>");
        return sb6.toString();
    }

    @Override // s21.f
    public String b() {
        return "Seek";
    }
}
