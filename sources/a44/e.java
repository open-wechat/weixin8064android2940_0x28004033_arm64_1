package a44;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import x34.j0;

/* loaded from: classes9.dex */
public abstract class e {

    /* renamed from: a */
    public static SharedPreferences f984a = a3.d();

    /* renamed from: b */
    public static boolean f985b = false;

    /* renamed from: c */
    public static boolean f986c = false;

    /* renamed from: d */
    public static boolean f987d = true;

    public static void a() {
        if (f987d) {
            m2.j("MicroMsg.DynamicBgCrashHelper", "markDrawEndPoint", null);
            f984a.edit().putInt("dynamic_bg_draw_start_point_count", 0).apply();
            f984a.edit().putBoolean("dynamic_bg_will_crash", false).apply();
            j0.c(true);
            f987d = false;
        }
    }

    public static void b() {
        m2.j("MicroMsg.DynamicBgCrashHelper", "markInitCrash", null);
        j0.c(false);
        if (f984a == null) {
            f984a = a3.d();
        }
        SharedPreferences sharedPreferences = f984a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean("dynamic_bg_init_crash", true).apply();
        }
        f986c = true;
    }

    public static void c() {
        if (f984a == null) {
            f984a = a3.d();
        }
        SharedPreferences sharedPreferences = f984a;
        if (sharedPreferences != null) {
            int i16 = sharedPreferences.getInt("dynamic_bg_init_start_point_count", 0);
            m2.j("MicroMsg.DynamicBgCrashHelper", "markInitStartPoint current: %d", Integer.valueOf(i16));
            if (i16 > 2) {
                j0.c(false);
                f984a.edit().putBoolean("dynamic_bg_will_crash", true).apply();
            }
            f984a.edit().putInt("dynamic_bg_init_start_point_count", i16 + 1).apply();
        }
    }

    public static void d() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = f984a;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putInt("dynamic_bg_init_start_point_count", 0);
            editorEdit.putInt("dynamic_bg_draw_start_point_count", 0);
            editorEdit.putBoolean("dynamic_bg_init_crash", false);
            editorEdit.putBoolean("dynamic_bg_will_crash", false);
            editorEdit.apply();
        }
        f986c = false;
        f985b = false;
    }
}
