package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class a7 implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask f76875d;

    public a7(JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask) {
        this.f76875d = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = this.f76875d;
        String string = (TextUtils.isEmpty(jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76852s) || !jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76852s.contains("video")) ? jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76854u.getString(R.string.a2g) : jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76854u.getString(R.string.a2m);
        Activity activity = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76854u;
        tw4.e1.J(activity, true, activity.getString(R.string.a2h, string), "", jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76854u.getString(R.string.a2j), jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76854u.getString(R.string.a2k), new y6(this), new z6(this));
        return true;
    }
}
