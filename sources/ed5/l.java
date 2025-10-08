package ed5;

import android.content.Context;

/* loaded from: classes11.dex */
public abstract class l {
    public static int a(Context context, String str) {
        if (context == null) {
            gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: check self permission: context is null", new Object[0]);
            return -1;
        }
        if (!gd5.l.b(str)) {
            return context.checkSelfPermission(str);
        }
        gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: requested permission is null or nil", new Object[0]);
        return -1;
    }
}
