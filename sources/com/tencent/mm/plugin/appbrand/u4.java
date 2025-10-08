package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class u4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRuntime f84049d;

    /* renamed from: e */
    public final /* synthetic */ Object f84050e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f84051f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandRuntimeContainer f84052g;

    public u4(AppBrandRuntimeContainer appBrandRuntimeContainer, AppBrandRuntime appBrandRuntime, Object obj, Runnable runnable) {
        this.f84052g = appBrandRuntimeContainer;
        this.f84049d = appBrandRuntime;
        this.f84050e = obj;
        this.f84051f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!(this.f84052g.f70514r.peekFirst() == this.f84049d) && !this.f84052g.F(this.f84049d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeContainer", "close with appId(%s), not top of stack, ignore", this.f84049d.f70470m);
            return;
        }
        AppBrandRuntime appBrandRuntimeI = this.f84052g.i(this.f84049d);
        if (appBrandRuntimeI != null) {
            appBrandRuntimeI.O0(this.f84049d.a0(), this.f84050e);
        } else {
            this.f84049d.N(this.f84050e);
        }
        Object[] objArr = new Object[3];
        objArr[0] = this.f84049d.f70470m;
        objArr[1] = appBrandRuntimeI == null ? "null" : appBrandRuntimeI.f70470m;
        objArr[2] = Boolean.valueOf(this.f84052g.f70518v);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "close before run(), out.appId[%s], willAppear.appId[%s], mIsActivityResumed[%b]", objArr);
        this.f84052g.J(appBrandRuntimeI, this.f84049d, new t4(this, appBrandRuntimeI));
    }
}
