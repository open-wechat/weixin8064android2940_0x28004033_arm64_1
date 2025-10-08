package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class b4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f72351a;

    public b4(h3 h3Var) {
        this.f72351a = h3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        final e65.b bVarC = e65.u.c();
        boolean zO = com.tencent.mm.plugin.appbrand.task.q.o(com.tencent.mm.plugin.appbrand.task.v0.WASERVICE, 2, new com.tencent.mm.plugin.appbrand.task.b0() { // from class: com.tencent.mm.plugin.appbrand.b4$$a
            @Override // com.tencent.mm.plugin.appbrand.task.b0
            public final void onReady() {
                bVarC.c(Boolean.TRUE);
            }
        }, "AppBrandRuntimeBoostStrategy.tryGetProcessPreloadedPageView");
        this.f72351a.h("tryGetProcessPreloadedPageView shouldWait[%b]", Boolean.valueOf(zO));
        if (zO) {
            com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f72351a.f73817b.f70470m, KSProcessWeAppLaunch.stepWaitForWebViewPreloadDone);
        } else {
            bVarC.c(Boolean.FALSE);
        }
        return Boolean.valueOf(zO);
    }
}
