package com.google.android.material.textfield;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f26256d;

    public f(TextInputLayout textInputLayout) {
        this.f26256d = textInputLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f26256d.f26211s1.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
