package com.tencent.mm.plugin.appbrand.launching.precondition;

import bv4.n0;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.g5;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.task.y0;
import com.tencent.mm.sdk.platformtools.m2;
import j11.v0;
import j11.w0;
import rd5.t0;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a */
    public final int f80135a;

    /* renamed from: b */
    public final w0 f80136b;

    /* renamed from: c */
    public final di5.q f80137c;

    /* renamed from: d */
    public final v0 f80138d;

    /* renamed from: e */
    public final boolean f80139e;

    /* renamed from: f */
    public final com.tencent.luggage.sdk.launching.p f80140f;

    public k0(int i16, w0 bundle, di5.q qVar, v0 v0Var, boolean z16, com.tencent.luggage.sdk.launching.p wxaColdStartMode) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        kotlin.jvm.internal.o.g(wxaColdStartMode, "wxaColdStartMode");
        this.f80135a = i16;
        this.f80136b = bundle;
        this.f80137c = qVar;
        this.f80138d = v0Var;
        this.f80139e = z16;
        this.f80140f = wxaColdStartMode;
    }

    public final void a() {
        try {
            g5.f79741a.a(this.f80136b);
            if (this.f80140f != com.tencent.luggage.sdk.launching.p.PRE_RENDER) {
                com.tencent.luggage.sdk.launching.p pVar = com.tencent.luggage.sdk.launching.p.HEADLESS;
            }
        } catch (Exception e16) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.n("MicroMsg.AppBrand.PreRenderPreconditionProcess", e16, "start()", new Object[0]);
            v0 v0Var = this.f80138d;
            if (v0Var != null) {
                v0.b(v0Var, -1, null, 2, null);
            }
        }
        LaunchParcel launchParcelG = g5.f79741a.g(this.f80136b);
        launchParcelG.P = this.f80140f;
        launchParcelG.d();
        String str2 = this.f80136b.f275952b;
        boolean z16 = true;
        String strF = !(str2 == null || str2.length() == 0) ? this.f80136b.f275952b : e0.f(launchParcelG);
        String strF2 = com.tencent.mm.plugin.appbrand.report.quality.s.f(launchParcelG, strF, false);
        if (strF != null && strF.length() != 0) {
            z16 = false;
        }
        if (!z16 && com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f80136b.f275954c)) {
            com.tencent.mm.plugin.appbrand.task.f0 f0Var = s0.f83978h;
            s0 s0VarA = f0Var.a();
            kotlin.jvm.internal.o.d(strF);
            com.tencent.luggage.sdk.processes.s sVarC = s0VarA.c(strF, this.f80136b.f275954c);
            if (sVarC != null) {
                m2.j("MicroMsg.AppBrand.PreRenderPreconditionProcess", "start(), requestId:" + this.f80135a + ", appId:" + strF + ", task already alive", null);
                AppBrandInitConfig appBrandInitConfig = sVarC.f29203d;
                kotlin.jvm.internal.o.e(appBrandInitConfig, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC");
                AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
                launchParcelG.b(appBrandInitConfigWC);
                appBrandInitConfigWC.S = launchParcelG.f80035u;
                appBrandInitConfigWC.V = launchParcelG.f80037w;
                appBrandInitConfigWC.f72867f2 = launchParcelG.G;
                appBrandInitConfigWC.f72875n2 = launchParcelG.N;
                LaunchParamsOptional launchParamsOptional = launchParcelG.f80028q;
                appBrandInitConfigWC.F1 = launchParamsOptional != null ? launchParamsOptional.f66313h : 0;
                appBrandInitConfigWC.H = launchParamsOptional != null ? launchParamsOptional.f66315m : null;
                appBrandInitConfigWC.C1 = launchParcelG.F;
                appBrandInitConfigWC.f72862a2 = new QualitySession(strF2, appBrandInitConfigWC, launchParcelG.f80024o, com.tencent.mm.plugin.appbrand.report.quality.s.d());
                appBrandInitConfigWC.g(strF2);
                appBrandInitConfigWC.f72862a2.f83049n = false;
                appBrandInitConfigWC.K1 = false;
                appBrandInitConfigWC.f28809w1 = launchParcelG.R;
                appBrandInitConfigWC.f28817z1 = js4.d.b();
                appBrandInitConfigWC.A1 = ((l44.a0) n0.c(l44.a0.class)).isTeenMode();
                com.tencent.mm.plugin.appbrand.launching.g0.a(appBrandInitConfigWC, launchParcelG.f80024o);
                AppBrandStatObject statObj = launchParcelG.f80024o;
                kotlin.jvm.internal.o.f(statObj, "statObj");
                f0Var.a().G(strF, new y0(appBrandInitConfigWC, statObj, null), new h0(appBrandInitConfigWC, this, launchParcelG));
                return;
            }
        }
        m2.j("MicroMsg.AppBrand.PreRenderPreconditionProcess", "start(), requestId:" + this.f80135a + ", appId:" + strF + ", task not alive", null);
        ((t0) t0.f344539d).a(new d0(this.f80135a, launchParcelG, strF2, new j0(this), this.f80138d, this.f80139e, this.f80140f));
    }
}
