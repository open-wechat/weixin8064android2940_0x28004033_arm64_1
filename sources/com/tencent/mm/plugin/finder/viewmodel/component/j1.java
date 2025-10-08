package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class j1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f126721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f126722e;

    public j1(l1 l1Var, c1 c1Var) {
        this.f126721d = l1Var;
        this.f126722e = c1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f126721d.G3(false, this.f126722e);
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
