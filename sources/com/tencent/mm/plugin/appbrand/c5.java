package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class c5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f72611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f72612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f72613f;

    public c5(d5 d5Var, AppBrandRuntime appBrandRuntime, Runnable runnable) {
        this.f72613f = d5Var;
        this.f72611d = appBrandRuntime;
        this.f72612e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime;
        d5 d5Var = this.f72613f;
        boolean z16 = d5Var.f73140e.f74045m.peekFirst() == d5Var.f73139d;
        AppBrandRuntime appBrandRuntime2 = this.f72611d;
        if (appBrandRuntime2 != null) {
            appBrandRuntime2.O0(this.f72613f.f73139d.a0(), null);
        } else {
            this.f72613f.f73139d.N(null);
        }
        this.f72612e.run();
        if (z16 && (appBrandRuntime = this.f72611d) != null) {
            appBrandRuntime.K();
            if (this.f72613f.f73140e.f74040e) {
                this.f72611d.L();
            }
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(z16);
        AppBrandRuntime appBrandRuntime3 = this.f72611d;
        objArr[1] = appBrandRuntime3 == null ? "null" : appBrandRuntime3.f70470m;
        objArr[2] = Boolean.valueOf(this.f72613f.f73140e.f74040e);
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "removeImpl closeTask.run(), outIsTopOfStackBefore[%b], below.appId[%s], mIsActivityResumed[%b]", objArr);
    }
}
