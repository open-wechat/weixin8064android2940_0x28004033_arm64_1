package i;

import android.app.Activity;

/* loaded from: classes15.dex */
public class d extends e {

    /* renamed from: b */
    public static final Class f265969b;

    static {
        try {
            f265969b = Class.forName("com.epicgames.ue4.GameActivity");
        } catch (Throwable unused) {
            f265969b = null;
        }
    }

    public d() {
        super(null);
    }

    @Override // i.e
    public Activity a() {
        try {
            return (Activity) f265969b.getMethod("Get", new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th6) {
            g.b.a(3, th6, "Get Activity failed", new Object[0]);
            return null;
        }
    }
}
