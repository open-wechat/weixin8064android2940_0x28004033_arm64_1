package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class r8 implements com.tencent.mm.plugin.appbrand.launching.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchParcel f82680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s8 f82681b;

    public r8(LaunchParcel launchParcel, s8 s8Var) {
        this.f82680a = launchParcel;
        this.f82681b = s8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.o0
    public final void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWidgetImpl", "run()-OnPreLaunchResultListener.onResult, config:" + appBrandInitConfigWC, null);
        if (appBrandInitConfigWC != null) {
            LaunchParcel launchParcel = this.f82680a;
            launchParcel.b(appBrandInitConfigWC);
            appBrandInitConfigWC.S = launchParcel.f80035u;
            appBrandInitConfigWC.V = launchParcel.f80037w;
            appBrandInitConfigWC.f72867f2 = launchParcel.G;
            appBrandInitConfigWC.f72875n2 = launchParcel.N;
            LaunchParamsOptional launchParamsOptional = launchParcel.f80028q;
            appBrandInitConfigWC.F1 = launchParamsOptional != null ? launchParamsOptional.f66313h : 0;
            appBrandInitConfigWC.H = launchParamsOptional != null ? launchParamsOptional.f66315m : null;
            com.tencent.mm.plugin.appbrand.launching.g0.a(appBrandInitConfigWC, appBrandStatObject);
            s8 s8Var = this.f82681b;
            s8Var.getClass();
            appBrandInitConfigWC.R1 = appBrandStatObject;
            s8Var.j(null, appBrandInitConfigWC);
        }
    }
}
