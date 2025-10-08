package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;

/* loaded from: classes11.dex */
public class u1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationCaptureUI f150312d;

    public u1(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150312d = scanTranslationCaptureUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150312d;
        scanTranslationCaptureUI.f150010n.setTranslationY((scanTranslationCaptureUI.f150010n.getHeight() + ((RelativeLayout.LayoutParams) scanTranslationCaptureUI.f150010n.getLayoutParams()).bottomMargin) * fFloatValue);
        scanTranslationCaptureUI.f150016t.setTranslationY(fFloatValue * (r1 + scanTranslationCaptureUI.f150016t.getHeight() + ((RelativeLayout.LayoutParams) scanTranslationCaptureUI.f150016t.getLayoutParams()).bottomMargin));
    }
}
