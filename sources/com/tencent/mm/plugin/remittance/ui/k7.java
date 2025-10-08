package com.tencent.mm.plugin.remittance.ui;

import android.animation.Animator;

/* loaded from: classes.dex */
public final class k7 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148471d;

    public k7(com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f148471d = o3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f148471d;
        o3Var.f198538g.getHeight();
        o3Var.f198538g.getPaddingBottom();
        o3Var.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
