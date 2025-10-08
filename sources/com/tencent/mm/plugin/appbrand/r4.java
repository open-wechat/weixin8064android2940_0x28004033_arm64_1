package com.tencent.mm.plugin.appbrand;

import android.app.Activity;

/* loaded from: classes8.dex */
public class r4 extends zc1.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f82671d;

    public r4(AppBrandRuntimeContainer appBrandRuntimeContainer) {
        this.f82671d = appBrandRuntimeContainer;
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f82671d;
        if (appBrandRuntimeContainer.r() == activity) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "onActivityDestroyed %s", activity.getLocalClassName());
            appBrandRuntimeContainer.L();
        }
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f82671d;
        if (appBrandRuntimeContainer.r() == activity) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "onActivityPaused %s", activity.getLocalClassName());
            appBrandRuntimeContainer.f70518v = false;
            appBrandRuntimeContainer.f70519w = true;
            appBrandRuntimeContainer.getOrientationHandler().onPause();
        }
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f82671d;
        if (appBrandRuntimeContainer.r() == activity) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "onActivityResumed %s", activity.getLocalClassName());
            appBrandRuntimeContainer.f70518v = true;
            appBrandRuntimeContainer.f70519w = false;
            appBrandRuntimeContainer.getOrientationHandler().onResume();
        }
    }
}
