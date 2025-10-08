package com.tencent.mm.plugin.appbrand.jsruntime;

import tq4.of;

/* loaded from: classes8.dex */
public abstract class h1 {
    public static boolean a(boolean z16) {
        if (of.f366644d && com.tencent.mm.sdk.platformtools.z.f182623h <= 671104511) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            return false;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_pre_compile_and_gen_codecache, 0) == 1;
    }
}
