package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class v4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f85389d;

    public v4(AppBrandRuntimeContainer appBrandRuntimeContainer) {
        this.f85389d = appBrandRuntimeContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime activeRuntime = this.f85389d.getActiveRuntime();
        if (activeRuntime != null) {
            activeRuntime.I();
        }
    }
}
