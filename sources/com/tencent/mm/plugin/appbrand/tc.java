package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public final class tc implements wb {

    /* renamed from: a */
    public AppBrandInitConfigWC f84008a;

    /* renamed from: b */
    public final k6 f84009b;

    public tc(AppBrandInitConfigWC updatedConfig, k6 rt5) {
        kotlin.jvm.internal.o.g(updatedConfig, "updatedConfig");
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f84008a = updatedConfig;
        this.f84009b = rt5;
    }

    @Override // com.tencent.mm.plugin.appbrand.wb
    public void a(AppBrandInitConfigWC newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        this.f84008a = newConfig;
    }

    @Override // com.tencent.mm.plugin.appbrand.wb
    public Boolean b(AppBrandInitConfigWC newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        com.tencent.mm.plugin.appbrand.page.h7 h7VarG2 = this.f84009b.g2();
        String str = h7VarG2 != null ? h7VarG2.f81875q1 : null;
        String str2 = newConfig.f72853i;
        AppBrandInitConfigWC appBrandInitConfigWC = this.f84008a;
        int i16 = appBrandInitConfigWC.R1.f82713f;
        int i17 = newConfig.R1.f82713f;
        com.tencent.luggage.sdk.launching.p pVar = appBrandInitConfigWC.M1;
        if (pVar != com.tencent.luggage.sdk.launching.p.PRE_RENDER || pVar == newConfig.M1 || !kotlin.jvm.internal.o.b(str, str2) || i16 != i17) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PreRenderAutoRelaunchLogicInterceptor", "shouldReLaunchOnConfigWillUpdate returns false, appId:" + this.f84009b.f70470m + ", currentOriginRouteUrl:" + str + ", newRouteUrl:" + str2 + ", oldScene:" + i16 + ", newScene:" + i17, null);
        return Boolean.FALSE;
    }
}
