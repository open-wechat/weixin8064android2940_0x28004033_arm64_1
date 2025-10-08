package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.sdk.platformtools.c2;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyUIProcessTask$ProcessResult f74003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandProcessProxyUI f74004e;

    public l(AppBrandProcessProxyUI appBrandProcessProxyUI, AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        this.f74004e = appBrandProcessProxyUI;
        this.f74003d = appBrandProxyUIProcessTask$ProcessResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iG;
        AppBrandProcessProxyUI appBrandProcessProxyUI = this.f74004e;
        v vVar = appBrandProcessProxyUI.f73936f;
        if ((vVar != null && !vVar.onInterceptFinishActivityAction()) || (iG = c2.g(appBrandProcessProxyUI.getIntent(), "key_running_mode", 0)) == 2 || iG == 3) {
            appBrandProcessProxyUI.finish();
        }
        appBrandProcessProxyUI.L6(this.f74003d);
    }
}
