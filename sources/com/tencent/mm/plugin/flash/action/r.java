package com.tencent.mm.plugin.flash.action;

import android.graphics.Point;
import android.hardware.Camera;
import com.tencent.mm.plugin.flash.view.FaceReflectMask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class r implements Camera.PreviewCallback {

    /* renamed from: d */
    public final /* synthetic */ Point f128977d;

    /* renamed from: e */
    public final /* synthetic */ s f128978e;

    public r(s sVar, Point point) {
        this.f128978e = sVar;
        this.f128977d = point;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        s sVar = this.f128978e;
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = sVar.f128982b;
        if (faceFlashActionPreviewLayout.I > 0.0f && faceFlashActionPreviewLayout.f128868J > 0) {
            FaceReflectMask faceReflectMask = faceFlashActionPreviewLayout.f128870e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            faceReflectMask.setProgress((jCurrentTimeMillis - r3.f128868J) / sVar.f128982b.I);
        }
        if (sVar.f128982b.E) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr = bArr2;
        }
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onPreviewFrame set data to yt", null);
        YtSDKKitFramework ytSDKKitFramework = YtSDKKitFramework.getInstance();
        Point point = this.f128977d;
        ytSDKKitFramework.updateWithFrameData(bArr, point.x, point.y, 1);
        com.tencent.mm.plugin.facedetect.model.v.b().c(bArr);
    }
}
