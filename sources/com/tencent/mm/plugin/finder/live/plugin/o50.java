package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class o50 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ w50 f107686d;

    public o50(w50 w50Var) {
        this.f107686d = w50Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "animatorSet onAnimationCancel", null);
        w50 w50Var = this.f107686d;
        w50Var.f108811x.setVisibility(4);
        w50Var.f108811x.setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "animatorSet onAnimationEnd", null);
        w50 w50Var = this.f107686d;
        w50Var.f108811x.setVisibility(4);
        w50Var.f108811x.setAlpha(1.0f);
        w50Var.t1();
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
