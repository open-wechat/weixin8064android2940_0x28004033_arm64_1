package com.tencent.mm.ui.contact;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class g9 implements ValueAnimator.AnimatorUpdateListener {
    public g9(SelectContactUI selectContactUI) {
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "onAnimationUpdate %s", Float.valueOf(((Float) valueAnimator.getAnimatedValue("translationY")).floatValue()));
    }
}
