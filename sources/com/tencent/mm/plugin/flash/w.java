package com.tencent.mm.plugin.flash;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class w implements Camera.PreviewCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Camera.PreviewCallback f129090d;

    public w(d0 d0Var, Camera.PreviewCallback previewCallback) {
        this.f129090d = previewCallback;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Camera.PreviewCallback previewCallback = this.f129090d;
        if (previewCallback != null) {
            previewCallback.onPreviewFrame(bArr, camera);
        }
        camera.addCallbackBuffer(bArr);
    }
}
