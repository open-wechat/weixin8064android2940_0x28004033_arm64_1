package i;

import android.app.Activity;

/* loaded from: classes15.dex */
public class c extends e {

    /* renamed from: b */
    public static final Class f265968b;

    static {
        try {
            f265968b = Class.forName("com.unity3d.player.UnityPlayer");
        } catch (Throwable unused) {
            f265968b = null;
        }
    }

    public c() {
        super(null);
    }

    @Override // i.e
    public Activity a() {
        try {
            return (Activity) f265968b.getField("currentActivity").get(null);
        } catch (Throwable th6) {
            g.b.a(3, th6, "Get Activity failed", new Object[0]);
            return null;
        }
    }
}
