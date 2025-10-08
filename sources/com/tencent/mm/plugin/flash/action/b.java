package com.tencent.mm.plugin.flash.action;

import android.graphics.Point;
import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class b implements Camera.PreviewCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Point f128919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128920e;

    public b(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, Point point) {
        this.f128920e = faceFlashActionPreviewLayout;
        this.f128919d = point;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128920e;
        if (faceFlashActionPreviewLayout.I > 0.0f && faceFlashActionPreviewLayout.f128868J > 0) {
            faceFlashActionPreviewLayout.f128870e.setProgress((System.currentTimeMillis() - faceFlashActionPreviewLayout.f128868J) / faceFlashActionPreviewLayout.I);
        }
        if (faceFlashActionPreviewLayout.E) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr = bArr2;
        }
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "logicReset onPreviewFrame set data to yt", null);
        YtSDKKitFramework ytSDKKitFramework = YtSDKKitFramework.getInstance();
        Point point = this.f128919d;
        ytSDKKitFramework.updateWithFrameData(bArr, point.x, point.y, 1);
        com.tencent.mm.plugin.facedetect.model.v.b().c(bArr);
    }
}
