package g41;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: f */
    public static volatile b f235995f = null;

    /* renamed from: g */
    public static volatile boolean f235996g = true;

    /* renamed from: a */
    public final int f235997a;

    /* renamed from: b */
    public final boolean f235998b;

    /* renamed from: c */
    public final String f235999c;

    /* renamed from: d */
    public final boolean f236000d;

    /* renamed from: e */
    public final boolean f236001e;

    public b(a aVar) {
        this.f235997a = aVar.f235990a;
        this.f235998b = aVar.f235991b;
        this.f235999c = aVar.f235992c;
        this.f236000d = aVar.f235993d;
        this.f236001e = aVar.f235994e;
    }

    public static synchronized b a() {
        if (f235995f == null) {
            f235995f = new b(new a());
        }
        return f235995f;
    }

    public String toString() {
        return "BleConfig{interval=" + this.f235997a + ", allowDuplicatesKey=" + this.f235998b + ", actionTimeOutTime=33000, debug=false, mainThread=true, serial=true, mode='" + this.f235999c + "', actionDelayTime=10, scanWorkaround=" + this.f236001e + '}';
    }
}
