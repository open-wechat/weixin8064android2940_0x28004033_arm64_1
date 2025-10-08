package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public class g8 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ h8 f81583d;

    public g8(h8 h8Var) {
        this.f81583d = h8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f81583d.e((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
