package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes8.dex */
public final class s0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ u0 f85964d;

    public s0(u0 u0Var) {
        this.f85964d = u0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        u0 u0Var = this.f85964d;
        if (kotlin.jvm.internal.o.b(u0Var.F, animation)) {
            u0Var.F = null;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        u0 u0Var = this.f85964d;
        if (kotlin.jvm.internal.o.b(u0Var.F, animation)) {
            u0Var.F = null;
        }
    }
}
