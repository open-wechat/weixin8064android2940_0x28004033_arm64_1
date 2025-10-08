package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f73748d;

    public g2(AppBrandRuntime appBrandRuntime) {
        this.f73748d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var = new e2(this);
        if (!this.f73748d.p1(e2Var)) {
            e2Var.run();
        }
        je.g.b("onReady", new f2(this));
    }
}
