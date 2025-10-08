package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class h6 extends f6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f73836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeSuspendingWatchDog$watch$1 f73837e;

    public h6(k6 k6Var, AppBrandRuntimeSuspendingWatchDog$watch$1 appBrandRuntimeSuspendingWatchDog$watch$1) {
        this.f73836d = k6Var;
        this.f73837e = appBrandRuntimeSuspendingWatchDog$watch$1;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        if (this.f73836d.M.b() == r11.b.SUSPEND && this.f73837e.d()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "onLowMemory(), runtime(" + this.f73836d.f70470m + ") suspended but still remaining in memory, enterSuspendTimestamp(" + this.f73837e.f70532d + ')', null);
            this.f73836d.O();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1761, 3);
        }
    }
}
