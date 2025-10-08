package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public final class y9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandUIMoveTaskToBackStubUI f85123d;

    public y9(AppBrandUIMoveTaskToBackStubUI appBrandUIMoveTaskToBackStubUI) {
        this.f85123d = appBrandUIMoveTaskToBackStubUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("finishFallbackTimerTask.run(), isFinishing:");
        AppBrandUIMoveTaskToBackStubUI appBrandUIMoveTaskToBackStubUI = this.f85123d;
        sb6.append(appBrandUIMoveTaskToBackStubUI.isFinishing());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIMoveTaskToBackStubUI", sb6.toString(), null);
        appBrandUIMoveTaskToBackStubUI.finish();
    }
}
