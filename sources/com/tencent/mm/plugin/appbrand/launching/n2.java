package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.id;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public abstract class n2 {
    public static void a(com.tencent.mm.plugin.appbrand.k6 k6Var) {
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        AppBrandSysConfigWC appBrandSysConfigWCI0 = k6Var.i0();
        AppBrandStatObject appBrandStatObjectH1 = k6Var.H1();
        id idVar = (id) k6Var.U1.b();
        boolean z16 = idVar.f73931b && !idVar.f73932c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskUsageRecorder", "updateUsage, appId %s, type %d, requestWithNotOpenFlagForDirectGame %b", appBrandInitConfigWCA0.f72848d, Integer.valueOf(appBrandInitConfigWCA0.f72851g), Boolean.valueOf(z16));
        new AppBrandTaskUsageRecorder$UpdateTask(new AppBrandTaskUsageRecorder$LaunchCheckParams(appBrandInitConfigWCA0, appBrandStatObjectH1, appBrandSysConfigWCI0.f258277r.pkgVersion, appBrandInitConfigWCA0.f28806v, appBrandInitConfigWCA0.f72862a2, k6Var.l2(false), com.tencent.mm.app.z.f51272c, k6Var.L2, z16)).d();
    }
}
