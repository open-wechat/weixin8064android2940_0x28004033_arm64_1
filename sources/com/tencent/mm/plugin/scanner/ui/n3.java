package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class n3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationResultUI f150263d;

    public n3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150263d = scanTranslationResultUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanTranslationResultUI scanTranslationResultUI = this.f150263d;
        if (fFloatValue <= 0.1f) {
            ImageView imageView = scanTranslationResultUI.f150032m;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("scanLine");
                throw null;
            }
            imageView.setAlpha(10 * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            ImageView imageView2 = scanTranslationResultUI.f150032m;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("scanLine");
                throw null;
            }
            imageView2.setAlpha((1.0f - fFloatValue) * 10);
        }
        ImageView imageView3 = scanTranslationResultUI.f150032m;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        int i16 = scanTranslationResultUI.f150043x;
        if (imageView3 != null) {
            imageView3.setTranslationY(fFloatValue * (i16 - imageView3.getHeight()));
        } else {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
    }
}
