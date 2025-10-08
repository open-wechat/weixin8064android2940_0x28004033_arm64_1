package com.tencent.mm.plugin.aa.ui;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public class h implements ValueAnimator.AnimatorUpdateListener {
    public h(AAImagPreviewUI aAImagPreviewUI) {
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }
}
