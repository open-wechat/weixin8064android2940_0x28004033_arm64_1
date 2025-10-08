package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public class f0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ h0 f179994d;

    public f0(h0 h0Var) {
        this.f179994d = h0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        h0 h0Var = this.f179994d;
        h0Var.f180027d.f179670b4.setAlpha(fFloatValue);
        h0Var.f180027d.f179666a4.setAlpha(fFloatValue);
        h0Var.f180027d.f179679d4.setTextAlpha(fFloatValue);
        h0Var.f180027d.f179684e4.setTextAlpha(fFloatValue);
        h0Var.f180027d.V3.setAlpha(fFloatValue);
    }
}
