package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;

/* loaded from: classes11.dex */
public class r1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150279d;

    public r1(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150279d = scanTranslationCaptureUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150279d;
        if (fFloatValue <= 0.1f) {
            scanTranslationCaptureUI.f150017u.setAlpha(10.0f * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            scanTranslationCaptureUI.f150017u.setAlpha((1.0f - fFloatValue) * 10.0f);
        }
        scanTranslationCaptureUI.f150017u.setTranslationY(fFloatValue * (scanTranslationCaptureUI.G - r0.getHeight()));
    }
}
