package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f86902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f86903e;

    public y4(AppBrandRuntimeContainer appBrandRuntimeContainer, AppBrandRuntime appBrandRuntime) {
        this.f86903e = appBrandRuntimeContainer;
        this.f86902d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f86903e;
        ue.p.a(appBrandRuntimeContainer.f82549d);
        appBrandRuntimeContainer.M(this.f86902d);
    }
}
