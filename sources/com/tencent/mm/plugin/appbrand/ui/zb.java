package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes6.dex */
public class zb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ac f85142d;

    public zb(ac acVar) {
        this.f85142d = acVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "showNeedDownloadConfirmDialog, downloading canceled", null);
        Intent intent = new Intent();
        ac acVar = this.f85142d;
        acVar.f84287d.setResult(2, intent);
        acVar.f84287d.finish();
    }
}
