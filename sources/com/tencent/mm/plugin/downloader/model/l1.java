package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91717e;

    public l1(com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var) {
        this.f91716d = aVar;
        this.f91717e = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGameDownloadManager", "new style, not wifi, reserve download task for wifi", null);
        j1.d(this.f91716d, this.f91717e, true, true);
    }
}
