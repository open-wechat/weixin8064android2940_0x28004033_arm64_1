package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class t4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f83767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u4 f83768e;

    public t4(u4 u4Var, AppBrandRuntime appBrandRuntime) {
        this.f83768e = u4Var;
        this.f83767d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime;
        this.f83768e.f84049d.f70478r.setVisibility(8);
        u4 u4Var = this.f83768e;
        u4Var.f84052g.f70514r.remove(u4Var.f84049d);
        u4 u4Var2 = this.f83768e;
        u4Var2.f84052g.f70515s.put(u4Var2.f84049d.f70470m, this.f83768e.f84049d);
        AppBrandRuntime appBrandRuntime2 = this.f83767d;
        if (appBrandRuntime2 != null) {
            this.f83768e.f84052g.P(appBrandRuntime2, false);
            this.f83768e.f84052g.Q(this.f83767d);
        }
        this.f83768e.f84049d.I();
        this.f83768e.f84049d.E0();
        if (this.f83768e.f84052g.f70518v && (appBrandRuntime = this.f83767d) != null) {
            appBrandRuntime.L();
        }
        Object[] objArr = new Object[3];
        objArr[0] = this.f83768e.f84049d.f70470m;
        AppBrandRuntime appBrandRuntime3 = this.f83767d;
        objArr[1] = appBrandRuntime3 == null ? "null" : appBrandRuntime3.f70470m;
        objArr[2] = Boolean.valueOf(this.f83768e.f84052g.f70518v);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "close run(), out.appId[%s], willAppear.appId[%s], mIsActivityResumed[%b]", objArr);
        Runnable runnable = this.f83768e.f84051f;
        if (runnable != null) {
            runnable.run();
        }
    }
}
