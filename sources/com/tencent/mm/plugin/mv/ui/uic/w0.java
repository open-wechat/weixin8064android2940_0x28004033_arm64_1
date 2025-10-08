package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class w0 extends k75.a {

    /* renamed from: d */
    public final /* synthetic */ y0 f142694d;

    public w0(y0 y0Var) {
        this.f142694d = y0Var;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        y0 y0Var = this.f142694d;
        y0Var.f142727e = false;
        y0Var.getActivity().finish();
        y0Var.getActivity().overridePendingTransition(0, 0);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        y0 y0Var = this.f142694d;
        y0Var.f142727e = false;
        y0Var.getActivity().finish();
        y0Var.getActivity().overridePendingTransition(0, 0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        this.f142694d.f142727e = true;
    }
}
