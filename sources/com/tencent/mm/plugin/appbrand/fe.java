package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class fe implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandInitConfigWC f73629d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandStatObject f73630e;

    /* renamed from: f */
    public final /* synthetic */ ge f73631f;

    public fe(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, ge geVar) {
        this.f73629d = appBrandInitConfigWC;
        this.f73630e = appBrandStatObject;
        this.f73631f = geVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppBrandInitConfigWC appBrandInitConfigWC = this.f73629d;
        appBrandInitConfigWC.f72873l2 = true;
        appBrandInitConfigWC.K1 = false;
        appBrandInitConfigWC.R1 = this.f73630e;
        appBrandInitConfigWC.h();
        AppBrandInitConfigWC appBrandInitConfigWC2 = this.f73629d;
        String instanceId = this.f73631f.f73808a.a0().f72862a2.f83042d;
        kotlin.jvm.internal.o.f(instanceId, "instanceId");
        k91.b bVar = k91.b.f287801e;
        appBrandInitConfigWC2.Q1 = new AppBrandRuntimeReloadReportBundle(instanceId, bVar.h());
        this.f73631f.f73808a.X0(this.f73629d, bVar.h());
    }
}
