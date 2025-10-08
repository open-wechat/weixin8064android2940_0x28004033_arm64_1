package com.tencent.mm.plugin.flash;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPreviewLayout f128998d;

    public c(FaceFlashPreviewLayout faceFlashPreviewLayout) {
        this.f128998d = faceFlashPreviewLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f128998d;
        mq2.a.j(faceFlashPreviewLayout.f128824e, is4.a.r(faceFlashPreviewLayout.getContext(), R.string.c7n));
    }
}
