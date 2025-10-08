package com.google.android.material.appbar;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ CollapsingToolbarLayout f25971d;

    public i(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f25971d = collapsingToolbarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f25971d.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
