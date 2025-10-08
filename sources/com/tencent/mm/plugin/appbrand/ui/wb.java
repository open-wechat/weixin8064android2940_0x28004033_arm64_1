package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes4.dex */
public class wb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandXWebDownloadProxyUI f85084d;

    public wb(AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI) {
        this.f85084d = appBrandXWebDownloadProxyUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onCreate, xweb is downloading, user canceled", null);
        Intent intent = new Intent();
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f85084d;
        appBrandXWebDownloadProxyUI.setResult(2, intent);
        appBrandXWebDownloadProxyUI.finish();
    }
}
