package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public class d4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TranslationResultUI f150199d;

    public d4(TranslationResultUI translationResultUI) {
        this.f150199d = translationResultUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        TranslationResultUI translationResultUI = this.f150199d;
        MultiTouchImageView multiTouchImageView = translationResultUI.f150148r;
        if (multiTouchImageView != null) {
            float f16 = 1.0f - fFloatValue;
            multiTouchImageView.setTranslationX(translationResultUI.f150156z * f16);
            translationResultUI.f150148r.setTranslationY(translationResultUI.A * f16);
            translationResultUI.f150148r.setScaleX((translationResultUI.f150154x * f16) + fFloatValue);
            translationResultUI.f150148r.setScaleY((f16 * translationResultUI.f150155y) + fFloatValue);
        }
    }
}
