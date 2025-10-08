package vc5;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static f f380942a = new j();

    public static void a(String str, Object obj) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof Exception)) {
            f380942a.e(str, obj.toString());
            return;
        }
        f380942a.e(str, "" + obj);
    }

    public static void b(String str) {
        c("RiskScanner", str);
    }

    public static void c(String str, Object obj) {
        if (obj == null) {
            return;
        }
        f380942a.i(str, obj.toString());
    }

    public static void d(String str, Object obj) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof Exception)) {
            f380942a.w(str, obj.toString());
            return;
        }
        f380942a.w(str, "" + obj);
    }

    public static void e(Throwable th6) {
        d("RiskScanner", th6);
    }
}
