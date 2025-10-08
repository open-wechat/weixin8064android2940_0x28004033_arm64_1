package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public abstract class s7 {

    /* renamed from: a */
    public static Boolean f84977a;

    /* renamed from: b */
    public static Boolean f84978b;

    /* renamed from: c */
    public static Boolean f84979c;

    /* renamed from: d */
    public static Boolean f84980d;

    /* renamed from: e */
    public static final int[] f84981e;

    /* renamed from: f */
    public static final String[] f84982f;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String[] strArrP = ym5.l.p(qy1.d.g().j("clicfg_android_appbrand_in_mm_fallback_scenes", "", true, true), ';');
        if (strArrP != null) {
            f84981e = new int[strArrP.length];
            for (int i16 = 0; i16 < strArrP.length; i16++) {
                f84981e[i16] = com.tencent.mm.sdk.platformtools.x8.O(strArrP[i16], 0);
            }
        } else {
            f84981e = new int[0];
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        String[] strArrP2 = ym5.l.p(qy1.d.g().j("clicfg_android_appbrand_in_mm_appids", "", true, true), ';');
        if (strArrP2 != null) {
            f84982f = strArrP2;
        } else {
            f84982f = new String[0];
        }
    }

    public static boolean a() {
        Boolean bool = f84979c;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        int i16 = (r4VarA == null || !d4.g()) ? Integer.MIN_VALUE : r4VarA.getInt("pref_key_run_in_mm_strategy_mmkv_config", Integer.MIN_VALUE);
        if (Integer.MIN_VALUE == i16) {
            i16 = !vn.w0.q() ? 0 : qy1.d.g().i("clicfg_android_appbrand_in_mm_strategy", 0, true, true);
        }
        return 1 == i16;
    }

    public static boolean b() {
        if (!d4.g()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        return r4VarA != null && r4VarA.getBoolean("enable_multi_system_recent_tasks", true);
    }

    public static void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null && r4VarA.getInt("pref_key_run_in_mm_strategy_mmkv_config", Integer.MIN_VALUE) != 2) {
            r4VarA.putInt("pref_key_run_in_mm_strategy_mmkv_config", z16 ? 1 : 0);
        }
        f84979c = Boolean.valueOf(z16);
    }

    public static boolean d(boolean z16) {
        if (!d4.g()) {
            return false;
        }
        try {
            com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
            if (r4VarA != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "setUseSingleProcessMMDispatchStrategy: [%b]", Boolean.valueOf(z16));
                if (r4VarA.getInt("pref_key_run_in_mm_strategy_mmkv_config", 2) != 1) {
                    return r4VarA.x("pref_key_run_in_mm_strategy_mmkv_config", z16 ? 2 : 0);
                }
            }
            return false;
        } finally {
            f84980d = Boolean.valueOf(z16);
        }
    }

    public static void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.putInt("enable_single_task_dispatch", z16 ? 1 : 0);
        }
        f84977a = Boolean.valueOf(z16);
    }

    public static void f(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.putInt("enable_three_proc_tasks_dispatch", z16 ? 1 : 0);
        }
        f84978b = Boolean.valueOf(z16);
    }

    public static boolean g() {
        Boolean bool = f84980d;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        int i16 = (r4VarA == null || !d4.g()) ? Integer.MIN_VALUE : r4VarA.getInt("pref_key_run_in_mm_strategy_mmkv_config", Integer.MIN_VALUE);
        if (Integer.MIN_VALUE == i16) {
            i16 = !vn.w0.q() ? 0 : qy1.d.g().i("clicfg_android_appbrand_in_mm_strategy", 0, true, true);
        }
        return 2 == i16;
    }

    public static boolean h() {
        Boolean bool = f84977a;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "useSingleTaskDispatchStrategy: mmkv is null", null);
            return false;
        }
        int i16 = r4VarA.getInt("enable_single_task_dispatch", 2);
        if (i16 == 1) {
            f84977a = Boolean.TRUE;
        } else if (i16 == 0) {
            f84977a = Boolean.FALSE;
        } else {
            int i17 = qy1.d.g().i("clicfg_android_appbrand_enable_task_single_strategy", 0, true, true);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            Boolean boolValueOf = Boolean.valueOf(i17 == 1);
            f84977a = boolValueOf;
            if (boolValueOf.booleanValue() && !vn.w0.q()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "useSingleTaskDispatchStrategy: test is64BitRuntime fail", null);
                f84977a = Boolean.FALSE;
            }
            f84977a.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "useSingleTaskDispatchStrategy: [%b]", f84977a);
        return f84977a.booleanValue();
    }

    public static boolean i() {
        Boolean bool = f84978b;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "useThreeTasksDispatchStrategy: mmkv is null", null);
            return false;
        }
        int i16 = r4VarA.getInt("enable_three_proc_tasks_dispatch", 2);
        if (i16 == 1) {
            f84978b = Boolean.TRUE;
        } else if (i16 == 0) {
            f84978b = Boolean.FALSE;
        } else {
            Boolean boolValueOf = Boolean.valueOf(qy1.d.g().i("clicfg_android_appbrand_enable_task_single_strategy", 0, true, true) == 2);
            f84978b = boolValueOf;
            if (boolValueOf.booleanValue() && !vn.w0.q()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "useThreeTasksDispatchStrategy: test is64BitRuntime fail", null);
                f84978b = Boolean.FALSE;
            }
            f84978b.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandTaskTestSwitcher", "useThreeTasksDispatchStrategy: [%b]", f84978b);
        return f84978b.booleanValue();
    }
}
