package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e65.b f73897d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.v0 f73898e;

    /* renamed from: f */
    public final /* synthetic */ String f73899f;

    /* renamed from: g */
    public final /* synthetic */ j3 f73900g;

    public i3(j3 j3Var, e65.b bVar, com.tencent.mm.plugin.appbrand.task.v0 v0Var, String str) {
        this.f73900g = j3Var;
        this.f73897d = bVar;
        this.f73898e = v0Var;
        this.f73899f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f73900g.f74037a.f73819d) {
                this.f73900g.f74037a.g("preloadAppService, ahead preload entered but EXPIRED", new Object[0]);
                this.f73897d.c(null);
                return;
            }
            ICommLibReader iCommLibReaderL2 = this.f73900g.f74037a.f73817b.l2(false);
            if (iCommLibReaderL2 == null) {
                this.f73897d.c(null);
                this.f73900g.f74037a.g("preloadAppService, ahead preload entered but get NULL reader", new Object[0]);
                return;
            }
            final com.tencent.mm.plugin.appbrand.service.c0 pVar = this.f73898e == com.tencent.mm.plugin.appbrand.task.v0.WAGAME ? new b31.p() : new com.tencent.mm.plugin.appbrand.service.c0();
            pVar.c0(iCommLibReaderL2);
            if ("wxb1320569c2a2b6d2".equals(this.f73900g.f74037a.f73817b.f70470m) && 1190 == this.f73900g.f74037a.f73817b.D1() && gf.a()) {
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.i3$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        pVar.Q0();
                    }
                };
                if (pVar.getF139120e() != null) {
                    runnable.run();
                } else {
                    pVar.P.addLast(runnable);
                }
            }
            com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit;
            pVar.N = new com.tencent.luggage.sdk.jsapi.component.service.u1(!this.f73900g.f74037a.f73817b.b0(), !this.f73900g.f74037a.f73817b.a0().d());
            pVar.K0(m0Var);
            this.f73900g.f74037a.h("preloadAppService, ahead preload DONE", new Object[0]);
            this.f73897d.c(pVar);
            try {
                com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f73899f, true).D = m0Var;
            } catch (Exception unused) {
                this.f73900g.f74037a.g("preloadAppService, ahead preload DONE but get NULL session", new Object[0]);
            }
            com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f73900g.f74037a.f73817b.f70470m, KSProcessWeAppLaunch.stepWaitForAppServiceAheadPreloadDone);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.AppBrandRuntimeBoostStrategy[preload]", th6, "preloadAppService, ahead preload EXCEPTION", new Object[0]);
            this.f73897d.c(null);
        }
    }
}
