package com.tencent.mm.ui;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public class na implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f196239d;

    public na(y9 y9Var) {
        this.f196239d = y9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f196239d.s0(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
    }
}
