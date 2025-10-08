package com.tencent.mm.plugin.appbrand.page;

import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes8.dex */
public class t7 extends com.tencent.luggage.sdk.jsapi.component.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f82012a;

    public t7(com.tencent.mm.plugin.appbrand.t8 t8Var) {
        this.f82012a = t8Var;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.m
    public com.tencent.mm.plugin.appbrand.report.model.h a(com.tencent.luggage.sdk.jsapi.component.b pageView) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f82012a;
        kotlin.jvm.internal.o.g(pageView, "pageView");
        StringBuilder sb6 = new StringBuilder("useForPageView appBrandService:");
        sb6.append(t8Var);
        sb6.append(" appBrandService.componentId:");
        sb6.append(t8Var != null ? Integer.valueOf(t8Var.hashCode()) : null);
        sb6.append(" pageView:");
        sb6.append(pageView);
        sb6.append(" preloadFlutter:false useForAppServiceId:");
        sb6.append(ke.h1.f288625e);
        sb6.append(" preloadSkylineRuntime:");
        sb6.append(ke.h1.f288623c);
        sb6.append(" skylineRuntimeId:");
        SkylineRuntime skylineRuntime = ke.h1.f288623c;
        sb6.append(skylineRuntime != null ? Integer.valueOf(skylineRuntime.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("SkylinePreloader", sb6.toString(), null);
        return new com.tencent.mm.plugin.appbrand.report.q0(pageView.getComponentId());
    }
}
