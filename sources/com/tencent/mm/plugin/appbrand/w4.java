package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f85686d;

    public w4(AppBrandRuntimeContainer appBrandRuntimeContainer) {
        this.f85686d = appBrandRuntimeContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f85686d;
        try {
            AppBrandRuntime activeRuntime = appBrandRuntimeContainer.getActiveRuntime();
            if (activeRuntime != null) {
                appBrandRuntimeContainer.P(activeRuntime, true);
                appBrandRuntimeContainer.Q(activeRuntime);
                activeRuntime.L();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandRuntimeContainer", e16, "doOnResume e=%s", e16);
            appBrandRuntimeContainer.O(e16);
        }
    }
}
