package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128965d;

    public n(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128965d = faceFlashActionPreviewLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128965d;
        faceFlashActionPreviewLayout.f128870e.setCircleMarginY(faceFlashActionPreviewLayout.f128872g.getTop() + faceFlashActionPreviewLayout.f128872g.getHeight() + is4.a.b(a3.f181960a, 48));
        faceFlashActionPreviewLayout.f128870e.invalidate();
        faceFlashActionPreviewLayout.e();
    }
}
