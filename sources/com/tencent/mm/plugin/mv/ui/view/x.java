package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f143163d;

    public x(a0 a0Var) {
        this.f143163d = a0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        a0 a0Var = this.f143163d;
        int i16 = a0Var.f142956p;
        if (i16 == 1) {
            a0Var.f142950g.setAlpha((int) (fFloatValue * 255));
        } else if (i16 != 2) {
            a0Var.f142951h.setAlpha((int) (fFloatValue * 255));
        } else {
            a0Var.f142949f.setAlpha((int) (fFloatValue * 255));
        }
        a0Var.f142948e.invalidate();
    }
}
