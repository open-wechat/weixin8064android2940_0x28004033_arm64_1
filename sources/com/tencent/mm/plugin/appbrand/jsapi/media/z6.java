package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class z6 implements DialogInterface.OnClickListener {
    public z6(a7 a7Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "user continue upload media file", null);
    }
}
