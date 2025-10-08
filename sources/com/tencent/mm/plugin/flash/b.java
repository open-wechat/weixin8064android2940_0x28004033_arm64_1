package com.tencent.mm.plugin.flash;

import android.graphics.ColorMatrixColorFilter;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ColorMatrixColorFilter f128996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPreviewLayout f128997e;

    public b(FaceFlashPreviewLayout faceFlashPreviewLayout, ColorMatrixColorFilter colorMatrixColorFilter) {
        this.f128997e = faceFlashPreviewLayout;
        this.f128996d = colorMatrixColorFilter;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f128997e;
        if (faceFlashPreviewLayout.f128841y) {
            faceFlashPreviewLayout.f128833q.Q6(is4.a.d(faceFlashPreviewLayout.getContext(), R.color.f35393an));
            faceFlashPreviewLayout.f128824e.setTextColor(is4.a.d(faceFlashPreviewLayout.getContext(), R.color.BW_100_Alpha_0_8));
            faceFlashPreviewLayout.f128825f.setTextColor(is4.a.d(faceFlashPreviewLayout.getContext(), R.color.BW_100_Alpha_0_8));
            faceFlashPreviewLayout.f128823d.setColorMatrixColorFilter(this.f128996d);
        }
    }
}
