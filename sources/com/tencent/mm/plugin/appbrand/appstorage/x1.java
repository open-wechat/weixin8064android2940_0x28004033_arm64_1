package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes8.dex */
public abstract class x1 {
    public static final void a(int i16, int i17, int i18, int i19, long j16, h21.o0 o0Var) {
        if (o0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("KVStoragePerformanceReport", "sysConfig is null", null);
            return;
        }
        if (!o0Var.f258279t) {
            com.tencent.mm.sdk.platformtools.m2.j("KVStoragePerformanceReport", "performance report off", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("KVStoragePerformanceReport", "report scheme=" + i16 + "  action=" + i17 + "  dataSize=" + i18 + "  count=" + i19 + "  cost=" + j16, null);
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(16336, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Long.valueOf(j16));
    }
}
