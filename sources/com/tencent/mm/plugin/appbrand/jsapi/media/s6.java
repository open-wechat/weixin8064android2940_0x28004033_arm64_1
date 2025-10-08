package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class s6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t6 f77207d;

    public s6(t6 t6Var) {
        this.f77207d = t6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "do cancel upload in 2G/3G/4G network", null);
        t6 t6Var = this.f77207d;
        t6Var.f77224h.a(t6Var.f77225i, t6Var.f77226m.o("cancel"));
        t6Var.f77223g.r();
    }
}
