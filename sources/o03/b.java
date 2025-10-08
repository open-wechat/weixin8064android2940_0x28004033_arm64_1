package o03;

/* loaded from: classes8.dex */
public final class b extends Enum {

    /* renamed from: f */
    public static final a f315865f;

    /* renamed from: g */
    public static final /* synthetic */ b[] f315866g;

    /* renamed from: h */
    public static final /* synthetic */ wh5.a f315867h;

    /* renamed from: d */
    public final String f315868d;

    /* renamed from: e */
    public final String f315869e;

    static {
        b[] bVarArr = {new b("RSA_ECB_PKCS1", 0, "RSA/None/PKCS1Padding", "RSAES-PKCS1-v1_5"), new b("RSA_ECB_OAEP_SHA256", 1, "RSA/ECB/OAEPWithSHA-256AndMGF1Padding", "RSA-OAEP"), new b("SHA256_WITH_RSA", 2, "SHA256withRSA", "RSASSA-PKCS1-v1_5"), new b("SHA256_WITH_RSA_PSS", 3, "SHA256withRSA/PSS", "RSA-PSS"), new b("AES_GCM", 4, "AES/GCM/NoPadding", "AES-GCM")};
        f315866g = bVarArr;
        f315867h = wh5.b.a(bVarArr);
        f315865f = new a(null);
    }

    public b(String str, int i16, String str2, String str3) {
        super(str, i16);
        this.f315868d = str2;
        this.f315869e = str3;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f315866g.clone();
    }
}
