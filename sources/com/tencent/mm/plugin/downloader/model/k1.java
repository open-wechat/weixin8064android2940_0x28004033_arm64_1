package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class k1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91713e;

    public k1(com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var) {
        this.f91712d = aVar;
        this.f91713e = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGameDownloadManager", "new style, not wifi, but download straight", null);
        j1.d(this.f91712d, this.f91713e, false, true);
    }
}
