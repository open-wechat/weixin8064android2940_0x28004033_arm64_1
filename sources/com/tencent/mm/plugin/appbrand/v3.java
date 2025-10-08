package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f85387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f85388e;

    public v3(w3 w3Var, e65.b bVar) {
        this.f85388e = w3Var;
        this.f85387d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f85388e.f85685b.f73819d) {
            this.f85387d.c(null);
            this.f85388e.f85685b.g("before doAheadPreloadPageView INTERRUPTED by runtime destroyed", new Object[0]);
            return;
        }
        h3 h3Var = this.f85388e.f85685b;
        h3Var.h("doAheadPreloadPageView START", new Object[0]);
        String str = h3Var.f73817b.f70470m;
        com.tencent.mm.plugin.appbrand.keylogger.w.g(str, KSProcessWeAppLaunch.stepWaitForWebViewAheadPreloadDone);
        ((e65.q) h3Var.i("doAheadPreloadPageView").s(new c4(h3Var, str)).b(new u3(this))).p(new t3(this));
    }
}
