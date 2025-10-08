package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f81194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f81195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f81196f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f81197g;

    public o4(AppBrandRuntimeContainer appBrandRuntimeContainer, AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, Runnable runnable) {
        this.f81197g = appBrandRuntimeContainer;
        this.f81194d = appBrandRuntime;
        this.f81195e = appBrandRuntime2;
        this.f81196f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime;
        boolean z16 = (this.f81197g.f70514r.peekFirst() == this.f81194d) || this.f81197g.F(this.f81194d);
        AppBrandRuntime appBrandRuntime2 = this.f81195e;
        if (appBrandRuntime2 != null) {
            appBrandRuntime2.O0(this.f81194d.a0(), null);
        } else {
            this.f81194d.N(null);
        }
        this.f81196f.run();
        if (z16 && (appBrandRuntime = this.f81195e) != null) {
            appBrandRuntime.K();
            if (this.f81197g.f70518v) {
                this.f81195e.L();
            }
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(z16);
        AppBrandRuntime appBrandRuntime3 = this.f81195e;
        objArr[1] = appBrandRuntime3 == null ? "null" : appBrandRuntime3.f70470m;
        objArr[2] = Boolean.valueOf(this.f81197g.f70518v);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "removeImpl closeTask.run(), outIsTopOfStackBefore[%b], below.appId[%s], mIsActivityResumed[%b]", objArr);
    }
}
