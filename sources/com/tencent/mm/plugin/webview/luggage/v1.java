package com.tencent.mm.plugin.webview.luggage;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class v1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f172604d;

    public v1(w1 w1Var) {
        this.f172604d = w1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f172604d.d((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
