package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class r80 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v80 f108070d;

    public r80(v80 v80Var) {
        this.f108070d = v80Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v80 v80Var = this.f108070d;
        v80Var.K0(8);
        v80Var.f108654s.setText(String.valueOf(v80Var.f108652q));
        v80Var.f3734d.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v80 v80Var = this.f108070d;
        v80Var.K0(8);
        int i16 = v80Var.f108652q;
        v80Var.f108653r = i16;
        v80Var.f108654s.setText(String.valueOf(i16));
        v80Var.f3734d.setAlpha(1.0f);
    }
}
