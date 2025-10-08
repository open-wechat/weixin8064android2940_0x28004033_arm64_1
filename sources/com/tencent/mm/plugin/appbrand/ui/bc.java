package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes4.dex */
public class bc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandXWebDownloadProxyUI f84383d;

    public bc(AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI) {
        this.f84383d = appBrandXWebDownloadProxyUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(366L, 3L, 1L, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "showNeedDownloadConfirmDialog, user canceled download", null);
        Intent intent = new Intent();
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f84383d;
        appBrandXWebDownloadProxyUI.setResult(2, intent);
        appBrandXWebDownloadProxyUI.finish();
    }
}
