package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f79082d;

    public k(n nVar) {
        this.f79082d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f79082d;
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = nVar.f79105e;
        if (appBrandJsBridgeBinding != null) {
            appBrandJsBridgeBinding.destroyRuntime();
            nVar.f79105e = null;
        }
    }
}
