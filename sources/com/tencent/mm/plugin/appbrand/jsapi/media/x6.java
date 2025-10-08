package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class x6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask f77290d;

    public x6(JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask) {
        this.f77290d = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "user cancel uploading the media file", null);
        dialogInterface.dismiss();
        JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = this.f77290d;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76850q = 1;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76851r = 1;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.d();
    }
}
