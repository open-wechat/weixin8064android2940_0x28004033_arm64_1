package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class qe$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f82652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k91.b f82653e;

    public /* synthetic */ qe$$a(k6 k6Var, k91.b bVar) {
        this.f82652d = k6Var;
        this.f82653e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final k6 k6Var = this.f82652d;
        final k91.b bVar = this.f82653e;
        LaunchParcel launchParcelA = h21.f0.a(k6Var.a0());
        launchParcelA.d();
        launchParcelA.M = new AppBrandRuntimeReloadReportBundle(k6Var.a0().f72862a2.f83042d, k91.b.f287800d.h());
        if (k91.b.f287806m == bVar) {
            k6Var.q1();
            k6Var.M.a(new ue(k6Var));
        }
        new AppBrandPreInitTask(k6Var.f70463d, launchParcelA, new com.tencent.mm.plugin.appbrand.launching.o0() { // from class: com.tencent.mm.plugin.appbrand.qe$$b
            @Override // com.tencent.mm.plugin.appbrand.launching.o0
            public final void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
                k6 k6Var2 = k6Var;
                k91.b bVar2 = bVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeRestartHelper", "showRestartPromptForAttrAsyncUpdated AppBrandPreInitTask callback %s", appBrandInitConfigWC);
                if (appBrandInitConfigWC == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeRestartHelper", "showRestartPromptForAttrAsyncUpdated preInitTask callback with null config, appId:%s", k6Var2.f70470m);
                    k6Var2.O();
                } else {
                    if (k6Var2.R || k6Var2.q0()) {
                        return;
                    }
                    appBrandInitConfigWC.R1 = appBrandStatObject;
                    if (k91.b.f287806m == bVar2) {
                        appBrandInitConfigWC.f72861t = true;
                    }
                    k6Var2.g1(new re(k6Var2, bVar2, appBrandInitConfigWC));
                }
            }
        }).C(true).E();
    }
}
