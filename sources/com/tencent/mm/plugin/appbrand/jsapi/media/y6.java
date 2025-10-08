package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class y6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a7 f77300d;

    public y6(a7 a7Var) {
        this.f77300d = a7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "user cancel upload the media file", null);
        a7 a7Var = this.f77300d;
        a7Var.f76875d.f76856w.cancel();
        JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = a7Var.f76875d;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76850q = 1;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76851r = 1;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.d();
    }
}
