package com.tencent.mm.plugin.appbrand;

import android.util.SparseIntArray;

/* loaded from: classes8.dex */
public class p5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f81270d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandRuntime f81271e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandRuntime f81272f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandRuntimeContainerWC f81273g;

    public p5(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC, Runnable runnable, AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2) {
        this.f81273g = appBrandRuntimeContainerWC;
        this.f81270d = runnable;
        this.f81271e = appBrandRuntime;
        this.f81272f = appBrandRuntime2;
    }

    @Override // java.lang.Runnable
    public void run() {
        o5 o5Var = new o5(this);
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.f81273g;
        AppBrandRuntime appBrandRuntime = this.f81271e;
        AppBrandRuntime appBrandRuntime2 = this.f81272f;
        SparseIntArray sparseIntArray = AppBrandRuntimeContainerWC.B;
        appBrandRuntimeContainerWC.getClass();
        Object[] objArr = new Object[6];
        objArr[0] = appBrandRuntime == null ? "null" : appBrandRuntime.f70470m;
        objArr[1] = appBrandRuntime2.f70470m;
        objArr[2] = Boolean.valueOf(appBrandRuntime2.R);
        objArr[3] = Boolean.valueOf(appBrandRuntime2.m());
        objArr[4] = Boolean.valueOf(appBrandRuntimeContainerWC.f70519w);
        objArr[5] = Integer.valueOf(appBrandRuntimeContainerWC.getStackSize());
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandRuntimeContainerLU[AppBrandSplashAd]", "onRuntimeClose entered, in.appId[%s], out.appId[%s], out.isFinishing[%b], out.canDoCloseAnimation[%b], mIsActivityPaused[%b], stackSize[%d]", objArr);
        ge.k kVar = new ge.k(appBrandRuntimeContainerWC, appBrandRuntime, appBrandRuntime2, o5Var);
        if (appBrandRuntimeContainerWC.f70519w) {
            appBrandRuntime2.f70469l1 = false;
        }
        if (!appBrandRuntime2.R) {
            if (appBrandRuntimeContainerWC.getStackSize() <= 1) {
                appBrandRuntimeContainerWC.V(true);
                return;
            } else if (appBrandRuntime2.m()) {
                ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).l(appBrandRuntime, null, appBrandRuntime2, kVar);
                return;
            } else {
                kVar.run();
                return;
            }
        }
        if (!appBrandRuntimeContainerWC.m(appBrandRuntime2)) {
            kVar.run();
            return;
        }
        if (appBrandRuntimeContainerWC.getStackSize() <= 1) {
            appBrandRuntimeContainerWC.V(false);
        } else if (appBrandRuntime2.m()) {
            ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).l(appBrandRuntime, null, appBrandRuntime2, kVar);
        } else {
            kVar.run();
        }
    }
}
