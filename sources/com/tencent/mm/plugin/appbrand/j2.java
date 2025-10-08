package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f74034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f74035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f74036f;

    public j2(AppBrandRuntime appBrandRuntime, Runnable runnable, Object obj) {
        this.f74036f = appBrandRuntime;
        this.f74034d = runnable;
        this.f74035e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime = this.f74036f;
        ue.p.a(appBrandRuntime.U());
        boolean zO0 = appBrandRuntime.o0();
        Runnable runnable = this.f74034d;
        if (!zO0 || appBrandRuntime.q0()) {
            xb xbVar = appBrandRuntime.f70464e;
            if (xbVar == null) {
                appBrandRuntime.G();
            } else {
                xbVar.n(appBrandRuntime);
            }
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        xb xbVar2 = appBrandRuntime.f70464e;
        if (xbVar2 != null && xbVar2.m(appBrandRuntime)) {
            appBrandRuntime.f70464e.p(appBrandRuntime, this.f74035e, runnable);
            return;
        }
        appBrandRuntime.I();
        if (runnable != null) {
            runnable.run();
        }
    }
}
