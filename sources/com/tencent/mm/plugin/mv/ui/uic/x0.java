package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class x0 extends k75.a {

    /* renamed from: d */
    public final /* synthetic */ y0 f142706d;

    public x0(y0 y0Var) {
        this.f142706d = y0Var;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        y0 y0Var = this.f142706d;
        y0Var.f142726d = false;
        y0Var.B3();
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        y0 y0Var = this.f142706d;
        y0Var.f142726d = false;
        y0Var.B3();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        y0 y0Var = this.f142706d;
        y0Var.f142726d = true;
        Object objC3 = y0Var.C3();
        if (objC3 != null) {
            ((com.tencent.mm.plugin.ball.service.d) objC3).Z1(true);
        }
    }
}
