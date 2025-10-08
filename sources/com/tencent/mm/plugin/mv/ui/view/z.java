package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ long f143174d;

    /* renamed from: e */
    public final /* synthetic */ a0 f143175e;

    public z(long j16, a0 a0Var) {
        this.f143174d = j16;
        this.f143175e = a0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        long currentPlayTime = animation.getCurrentPlayTime();
        long j16 = this.f143174d;
        long j17 = j16 - 3000;
        a0 a0Var = this.f143175e;
        if (currentPlayTime > j17) {
            animation.cancel();
            animation.removeAllUpdateListeners();
            a0Var.j(j16);
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        a0Var.f142955o = a0.f142944v * ((Float) animatedValue).floatValue();
        int currentPlayTime2 = 1 - (((int) (animation.getCurrentPlayTime() / 400.0f)) % 3);
        a0Var.f142953m = currentPlayTime2;
        if (currentPlayTime2 < 0) {
            a0Var.f142953m = currentPlayTime2 + 3;
        }
        a0Var.f142948e.invalidate();
    }
}
