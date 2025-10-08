package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128961d;

    public l(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128961d = faceFlashActionPreviewLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128961d;
        faceFlashActionPreviewLayout.f128871f.setVisibility(8);
        faceFlashActionPreviewLayout.f128881r.R6(faceFlashActionPreviewLayout.d(90037, is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7q)));
    }
}
