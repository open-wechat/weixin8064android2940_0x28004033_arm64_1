package com.tencent.mm.plugin.flash.action;

import android.graphics.ColorMatrixColorFilter;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ColorMatrixColorFilter f128925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128926e;

    public d(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, ColorMatrixColorFilter colorMatrixColorFilter) {
        this.f128926e = faceFlashActionPreviewLayout;
        this.f128925d = colorMatrixColorFilter;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128926e;
        if (faceFlashActionPreviewLayout.A) {
            faceFlashActionPreviewLayout.f128881r.Q6(is4.a.d(faceFlashActionPreviewLayout.getContext(), R.color.f35393an));
            faceFlashActionPreviewLayout.f128873h.setTextColor(is4.a.d(faceFlashActionPreviewLayout.getContext(), R.color.BW_100_Alpha_0_8));
            faceFlashActionPreviewLayout.f128871f.setTextColor(is4.a.d(faceFlashActionPreviewLayout.getContext(), R.color.BW_100_Alpha_0_8));
            faceFlashActionPreviewLayout.f128870e.setColorMatrixColorFilter(this.f128925d);
        }
    }
}
