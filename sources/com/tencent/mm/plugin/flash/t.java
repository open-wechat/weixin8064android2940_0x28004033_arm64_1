package com.tencent.mm.plugin.flash;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceFlashUI f129054d;

    public t(FaceFlashUI faceFlashUI) {
        this.f129054d = faceFlashUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashUI faceFlashUI = this.f129054d;
        FaceFlashProcessLayout faceFlashProcessLayout = faceFlashUI.f128856f;
        faceFlashProcessLayout.f128852n.cancel();
        faceFlashProcessLayout.f128853o.cancel();
        faceFlashProcessLayout.f128854p.cancel();
        FaceFlashPreviewLayout faceFlashPreviewLayout = faceFlashUI.f128855e;
        faceFlashPreviewLayout.getClass();
        m2.j("MicroMsg.FaceFlashManager", "release", null);
        faceFlashPreviewLayout.f128836t.release();
        faceFlashPreviewLayout.N.cancel();
        faceFlashUI.f128862o.dead();
        faceFlashUI.f128863p.dead();
    }
}
