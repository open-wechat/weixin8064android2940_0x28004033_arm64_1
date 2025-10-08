package vc1;

import bv4.n0;
import iw1.d0;
import iw1.e0;
import l44.a0;

/* loaded from: classes6.dex */
public abstract class a {
    public static boolean a() {
        return ((a0) n0.c(a0.class)).isTeenMode() && ((a0) n0.c(a0.class)).Ob() != 1;
    }

    public static boolean b() {
        if (a()) {
            return false;
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_appbrand_recommend_use_fake_native, -1) == 1;
    }

    public static boolean c() {
        if (a()) {
            return false;
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_app_brand_find_more_entry_use_fake_native, 0) > 0;
    }
}
