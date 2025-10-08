package d7;

import android.content.Context;

/* loaded from: classes15.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static c f208456a;

    public static c c(Context context) {
        if (f208456a == null) {
            synchronized (c.class) {
                if (f208456a == null) {
                    f208456a = new i(context);
                }
            }
        }
        return f208456a;
    }

    public abstract void a(String str, int i16, int i17, int i18, int i19);

    public abstract void b(String str, int i16, int i17, int i18, int i19);

    public abstract int d(String str);

    public abstract void e();
}
