package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128930d;

    public e(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128930d = faceFlashActionPreviewLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128930d;
        faceFlashActionPreviewLayout.f128873h.setText(is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7n));
    }
}
