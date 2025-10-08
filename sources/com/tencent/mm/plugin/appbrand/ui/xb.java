package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;

/* loaded from: classes6.dex */
public class xb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandXWebDownloadProxyUI f85108d;

    public xb(AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI) {
        this.f85108d = appBrandXWebDownloadProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandXWebDownloadProxyUI.f84259i = true;
        Intent intent = new Intent();
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f85108d;
        appBrandXWebDownloadProxyUI.setResult(0, intent);
        appBrandXWebDownloadProxyUI.finish();
    }
}
