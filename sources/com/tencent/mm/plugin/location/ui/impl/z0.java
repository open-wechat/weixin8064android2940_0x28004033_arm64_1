package com.tencent.mm.plugin.location.ui.impl;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class z0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136302d;

    public z0(w1 w1Var) {
        this.f136302d = w1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        w1 w1Var = this.f136302d;
        ViewGroup.LayoutParams layoutParams = w1Var.f136254q1.getLayoutParams();
        layoutParams.height = iIntValue;
        w1Var.f136254q1.setLayoutParams(layoutParams);
    }
}
