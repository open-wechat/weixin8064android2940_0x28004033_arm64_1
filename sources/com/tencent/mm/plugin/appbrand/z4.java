package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f86926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f86927e;

    public z4(AppBrandRuntimeContainer appBrandRuntimeContainer, AppBrandRuntime appBrandRuntime) {
        this.f86927e = appBrandRuntimeContainer;
        this.f86926d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "dl: removeImpl, cleanupOut.run(), appId[%s]", this.f86926d.f70470m);
        this.f86926d.Y0(this.f86927e.f70522z);
        this.f86926d.G();
        this.f86927e.f70513q.removeView(this.f86926d.f70478r);
        this.f86927e.f70515s.remove(this.f86926d.f70470m);
        this.f86927e.f70514r.remove(this.f86926d);
    }
}
