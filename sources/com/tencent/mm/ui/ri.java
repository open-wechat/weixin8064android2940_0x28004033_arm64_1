package com.tencent.mm.ui;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public class ri implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ImageView f196558d;

    public ri(si siVar, ImageView imageView) {
        this.f196558d = imageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f196558d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
