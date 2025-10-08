package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class f8 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h8 f106607d;

    public f8(h8 h8Var) {
        this.f106607d = h8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        h8 h8Var = this.f106607d;
        h8Var.f3734d.setVisibility(8);
        h8Var.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        h8 h8Var = this.f106607d;
        h8Var.f3734d.setVisibility(8);
        h8Var.getClass();
    }
}
