package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.a1;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.m2;
import j11.v0;

/* loaded from: classes8.dex */
public final class a0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f80070a;

    public a0(d0 d0Var) {
        this.f80070a = d0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.a1
    public boolean a(String[] instanceIdHolder) {
        kotlin.jvm.internal.o.g(instanceIdHolder, "instanceIdHolder");
        com.tencent.mm.plugin.appbrand.task.f0 f0Var = s0.f83978h;
        s0 s0VarA = f0Var.a();
        d0 d0Var = this.f80070a;
        com.tencent.luggage.sdk.processes.s sVarD = s0VarA.d(d0Var.f80080f);
        if (sVarD == null) {
            instanceIdHolder[0] = d0Var.f80080f;
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            nh5.a.a(2, sVarD.f29201b);
        }
        instanceIdHolder[0] = com.tencent.mm.plugin.appbrand.report.quality.s.f(d0Var.f80079e, sVarD.f29200a, true);
        com.tencent.luggage.sdk.processes.r.u(f0Var.a(), sVarD.f29200a, sVarD.f29201b, false, 4, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p0
    /* renamed from: c */
    public void b(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, int i16) {
        m2.j("MicroMsg.AppBrandPreRenderColdStartService.Loader", "run()-OnPreLaunchResultListener.onResult, result:" + i16 + " config:" + appBrandInitConfigWC, null);
        d0 d0Var = this.f80070a;
        if (appBrandInitConfigWC == null) {
            v0 v0Var = d0Var.f80082h;
            if (v0Var != null) {
                v0.b(v0Var, -3, null, 2, null);
                return;
            }
            return;
        }
        d0Var.f80079e.b(appBrandInitConfigWC);
        LaunchParcel launchParcel = d0Var.f80079e;
        appBrandInitConfigWC.S = launchParcel.f80035u;
        appBrandInitConfigWC.V = launchParcel.f80037w;
        appBrandInitConfigWC.f72867f2 = launchParcel.G;
        appBrandInitConfigWC.f72875n2 = launchParcel.N;
        LaunchParamsOptional launchParamsOptional = launchParcel.f80028q;
        appBrandInitConfigWC.F1 = launchParamsOptional != null ? launchParamsOptional.f66313h : 0;
        appBrandInitConfigWC.H = launchParamsOptional != null ? launchParamsOptional.f66315m : null;
        com.tencent.mm.plugin.appbrand.launching.g0.a(appBrandInitConfigWC, appBrandStatObject);
        di5.p pVar = d0Var.f80081g;
        if (pVar != null) {
            kotlin.jvm.internal.o.d(appBrandStatObject);
            pVar.invoke(appBrandInitConfigWC, appBrandStatObject);
        }
    }
}
