package com.tencent.mm.ui.tools;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class z2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f197541d;

    public z2(n3 n3Var, i3 i3Var) {
        this.f197541d = i3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        i3 i3Var = this.f197541d;
        if (i3Var instanceof j3) {
            ((j3) i3Var).b(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }
}
