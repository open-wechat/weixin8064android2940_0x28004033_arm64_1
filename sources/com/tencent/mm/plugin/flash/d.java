package com.tencent.mm.plugin.flash;

import android.graphics.Point;
import android.hardware.Camera;
import com.tencent.mm.plugin.flash.view.FaceFlashReflectMask;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class d implements Camera.PreviewCallback {

    /* renamed from: d */
    public final /* synthetic */ Point f128999d;

    /* renamed from: e */
    public final /* synthetic */ e f129000e;

    public d(e eVar, Point point) {
        this.f129000e = eVar;
        this.f128999d = point;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        e eVar = this.f129000e;
        FaceFlashPreviewLayout faceFlashPreviewLayout = eVar.f129019a;
        if (faceFlashPreviewLayout.F > 0.0f) {
            FaceFlashReflectMask faceFlashReflectMask = faceFlashPreviewLayout.f128823d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            faceFlashReflectMask.setProgress((jCurrentTimeMillis - r7.G) / eVar.f129019a.F);
        }
        YtSDKKitFramework ytSDKKitFramework = YtSDKKitFramework.getInstance();
        Point point = this.f128999d;
        ytSDKKitFramework.updateWithFrameData(bArr, point.x, point.y, 1);
        com.tencent.mm.plugin.facedetect.model.v.b().c(bArr);
    }
}
