package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public abstract class y5 {
    public static void a(int i16, AppBrandInitConfigWC appBrandInitConfigWC) {
        if (appBrandInitConfigWC == null) {
            return;
        }
        b(i16, appBrandInitConfigWC.f72848d, appBrandInitConfigWC.L, appBrandInitConfigWC.f72851g, appBrandInitConfigWC.f28816z);
    }

    public static void b(int i16, String str, int i17, int i18, int i19) {
        c(i16, str, i17, i18, h21.r2.a(i19));
    }

    public static void c(int i16, String str, int i17, int i18, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeStartupReporter", "reportStartupIDKEY, key:%d, appId:%s, appVersion:%d, versionType:%d, isGame:%b", Integer.valueOf(i16), str, Integer.valueOf(i17), Integer.valueOf(i18), Boolean.valueOf(z16));
        int i19 = z16 ? e41.h.CTRL_INDEX : 369;
        try {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(i19, i16, 1L, false);
            com.tencent.mm.plugin.appbrand.report.s0.i(str, i17, i18, i19, i16, 1);
        } catch (Exception unused) {
        }
    }
}
