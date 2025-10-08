package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f73896d;

    public i2(AppBrandRuntime appBrandRuntime) {
        this.f73896d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime = this.f73896d;
        xb xbVar = appBrandRuntime.f70464e;
        if (xbVar == null) {
            appBrandRuntime.G();
        } else {
            xbVar.n(appBrandRuntime);
        }
    }
}
