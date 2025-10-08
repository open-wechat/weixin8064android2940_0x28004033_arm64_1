package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class k3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f79143a;

    public k3(h3 h3Var) {
        this.f79143a = h3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        final e65.b bVarC = e65.u.c();
        boolean zO = com.tencent.mm.plugin.appbrand.task.q.o(com.tencent.mm.plugin.appbrand.task.v0.c(this.f79143a.f73817b.L1()), 1, new com.tencent.mm.plugin.appbrand.task.b0() { // from class: com.tencent.mm.plugin.appbrand.k3$$a
            @Override // com.tencent.mm.plugin.appbrand.task.b0
            public final void onReady() {
                bVarC.c(Boolean.TRUE);
            }
        }, "AppBrandRuntimeBoostStrategy.preloadAppService");
        if (zO) {
            com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f79143a.f73817b.f70470m, KSProcessWeAppLaunch.stepWaitForAppServicePreloadDone);
        } else {
            bVarC.c(Boolean.FALSE);
        }
        return Boolean.valueOf(zO);
    }
}
