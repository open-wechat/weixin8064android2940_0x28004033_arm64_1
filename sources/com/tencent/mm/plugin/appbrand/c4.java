package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.xweb.WebView;

/* loaded from: classes8.dex */
public class c4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f72609a;

    /* renamed from: b */
    public final /* synthetic */ h3 f72610b;

    public c4(h3 h3Var, String str) {
        this.f72610b = h3Var;
        this.f72609a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.appbrand.task.z zVar = com.tencent.mm.plugin.appbrand.task.q.f83951a;
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = null;
        if (!WebView.K0()) {
            this.f72610b.h("doAheadPreloadPageView INTERRUPTED by kernel(%s)", WebView.getCurrentModuleWebCoreType().name());
            com.tencent.mm.plugin.appbrand.keylogger.w.b(this.f72609a, KSProcessWeAppLaunch.stepWaitForWebViewAheadPreloadDone);
        } else if (this.f72610b.f73819d) {
            this.f72610b.g("doAheadPreloadPageView INTERRUPTED by runtime destroyed", new Object[0]);
        } else {
            ICommLibReader iCommLibReaderL2 = this.f72610b.f73817b.l2(false);
            if (iCommLibReaderL2 == null) {
                this.f72610b.g("doAheadPreloadPageView get NULL LibReader from Runtime", new Object[0]);
            } else {
                if (this.f72610b.f73817b.a0().d()) {
                    int i16 = com.tencent.mm.plugin.appbrand.app.q7.f70901a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSkylineBootGuard", "<clinit>", null);
                    ne.j0 j0Var = ne.j0.f310591a;
                    h7Var = (j0Var.a(iCommLibReaderL2) && j0Var.b()) ? com.tencent.mm.plugin.appbrand.page.h7.e2((com.tencent.mm.plugin.appbrand.service.c0) this.f72610b.f73817b.f70473p) : new com.tencent.mm.plugin.appbrand.page.h7();
                } else {
                    h7Var = new com.tencent.mm.plugin.appbrand.page.h7();
                }
                h7Var.c0(iCommLibReaderL2);
                com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit;
                h7Var.X1(m0Var);
                try {
                    com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f72609a, true).E = m0Var;
                } catch (Exception unused) {
                    this.f72610b.g("doAheadPreloadPageView DONE but get NULL session", new Object[0]);
                }
                this.f72610b.h("doAheadPreloadPageView DONE", new Object[0]);
                com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f72609a, KSProcessWeAppLaunch.stepWaitForWebViewAheadPreloadDone);
            }
        }
        return h7Var;
    }
}
