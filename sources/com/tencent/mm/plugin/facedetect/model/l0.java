package com.tencent.mm.plugin.facedetect.model;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class l0 implements Camera.PreviewCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Camera.PreviewCallback f94477d;

    public l0(n0 n0Var, Camera.PreviewCallback previewCallback) {
        this.f94477d = previewCallback;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Camera.PreviewCallback previewCallback = this.f94477d;
        if (previewCallback != null) {
            previewCallback.onPreviewFrame(bArr, camera);
        }
        camera.addCallbackBuffer(bArr);
    }
}
