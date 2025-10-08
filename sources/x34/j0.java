package x34;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import vn.w0;

/* loaded from: classes9.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final wu0.g f419873a;

    /* renamed from: b, reason: collision with root package name */
    public static final wu0.g f419874b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f419875c;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417290k = 512;
        fVar.f417289j = 512;
        fVar.f417288i = 5;
        fVar.f417281b = true;
        fVar.f417280a = true;
        f419873a = fVar.a();
        wu0.f fVar2 = new wu0.f();
        fVar2.f417290k = 512;
        fVar2.f417289j = 512;
        fVar2.f417288i = 1;
        fVar2.f417280a = true;
        f419874b = fVar2.a();
        f419875c = false;
    }

    public static void a() {
        boolean z16;
        SharedPreferences sharedPreferencesD = a3.d();
        if (sharedPreferencesD == null) {
            return;
        }
        boolean z17 = false;
        boolean z18 = sharedPreferencesD.getBoolean("enable_dynamic_background_for_test", false);
        if (z18) {
            m2.j("MicroMsg.TaskBarConfig", "initEnableNativeDynamicBackground enableForTest: %b", Boolean.valueOf(z18));
            f419875c = true;
            c(true);
            a44.e.d();
            return;
        }
        if (w0.q()) {
            boolean z19 = sharedPreferencesD.getBoolean("enable_dynamic_background", true);
            f419875c = z19;
            m2.j("MicroMsg.TaskBarConfig", "dynamicbg enable state: %b", Boolean.valueOf(z19));
        } else {
            f419875c = false;
        }
        SharedPreferences sharedPreferences = a44.e.f984a;
        if (sharedPreferences != null) {
            int i16 = sharedPreferences.getInt("dynamic_bg_init_start_point_count", 0);
            int i17 = a44.e.f984a.getInt("dynamic_bg_draw_start_point_count", 0);
            boolean z26 = a44.e.f984a.getBoolean("dynamic_bg_init_crash", false);
            a44.e.f986c = z26;
            if (z26 || i16 >= 2 || i17 >= 2) {
                a44.e.f985b = true;
                a44.e.f984a.edit().putBoolean("dynamic_bg_will_crash", true).apply();
                z16 = true;
            } else {
                a44.e.f985b = false;
                z16 = false;
            }
        } else {
            z16 = false;
        }
        if (z16) {
            int i18 = sharedPreferencesD.getInt("dynamic_background_version", -1);
            m2.j("MicroMsg.TaskBarConfig", "localVersion %d, currentVersion: %d", Integer.valueOf(i18), 1);
            if (i18 != 1) {
                m2.j("MicroMsg.TaskBarConfig", "ignore crash because of new version", Integer.valueOf(i18), 1);
                sharedPreferencesD.edit().putInt("dynamic_background_version", 1).apply();
                a44.e.d();
                c(true);
            } else {
                m2.j("MicroMsg.TaskBarConfig", "disable dynamicBackground because of crash", null);
                c(false);
                z17 = z16;
            }
        } else {
            z17 = z16;
        }
        m2.j("MicroMsg.TaskBarConfig", "AppBrandDesktopConfig initEnableNativeDynamicBackground: %b, willCrash: %b", Boolean.valueOf(f419875c), Boolean.valueOf(z17));
    }

    public static boolean b() {
        Thread.currentThread().getId();
        return f419875c;
    }

    public static void c(boolean z16) {
        SharedPreferences sharedPreferencesD;
        m2.j("MicroMsg.TaskBarConfig", "setEnableNativeDynamicBackground enable: %b", Boolean.valueOf(z16));
        if (f419875c != z16 && (sharedPreferencesD = a3.d()) != null) {
            sharedPreferencesD.edit().putBoolean("enable_dynamic_background", z16).apply();
        }
        f419875c = z16;
    }
}
