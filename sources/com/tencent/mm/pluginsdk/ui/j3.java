package com.tencent.mm.pluginsdk.ui;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public class j3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f180442d;

    public j3(k3 k3Var) {
        this.f180442d = k3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).floatValue();
        k3 k3Var = this.f180442d;
        k3Var.getClass();
        k3Var.invalidateSelf();
    }
}
