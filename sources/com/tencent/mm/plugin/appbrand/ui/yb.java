package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes4.dex */
public class yb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandXWebDownloadProxyUI f85125d;

    public yb(AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI) {
        this.f85125d = appBrandXWebDownloadProxyUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "showLoading, user canceled download", null);
        Intent intent = new Intent();
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f85125d;
        appBrandXWebDownloadProxyUI.setResult(2, intent);
        appBrandXWebDownloadProxyUI.finish();
    }
}
