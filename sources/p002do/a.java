package p002do;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a */
    public static int f215114a;

    public static boolean a() {
        if (f215114a == 0) {
            SharedPreferences sharedPreferencesD = a3.d();
            if (sharedPreferencesD == null || !sharedPreferencesD.getBoolean("settings_support_swipe", true)) {
                f215114a = 2;
            } else {
                f215114a = 1;
            }
        }
        return f215114a == 1;
    }

    public static void b(boolean z16) {
        SharedPreferences sharedPreferencesD = a3.d();
        boolean z17 = sharedPreferencesD.getBoolean("settings_support_swipe", true);
        if (z17 != z16) {
            sharedPreferencesD.edit().putBoolean("settings_support_swipe", z16).commit();
        }
        m2.j("MicroMsg.StyleUtil", "switchSwipebackMode, from %B to %B", Boolean.valueOf(z17), Boolean.valueOf(z16));
    }
}
