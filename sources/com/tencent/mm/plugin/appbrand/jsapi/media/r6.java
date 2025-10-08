package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class r6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t6 f77198d;

    public r6(t6 t6Var) {
        this.f77198d = t6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "do confirm upload in 2G/3G/4G network", null);
        t6 t6Var = this.f77198d;
        t6Var.f77223g.getClass();
        t6Var.f77223g.d();
    }
}
