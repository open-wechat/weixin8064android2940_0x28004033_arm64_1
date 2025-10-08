package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.ValueAnimator;

/* loaded from: classes14.dex */
public class u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ v f201265d;

    public u(v vVar) {
        this.f201265d = vVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        v vVar = this.f201265d;
        vVar.f201284c.setAlpha(iFloatValue);
        vVar.f201285d.setAlpha(iFloatValue);
        vVar.f201300s.invalidate();
    }
}
