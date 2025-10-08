package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class u10 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ v10 f108485d;

    public u10(v10 v10Var) {
        this.f108485d = v10Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v10 v10Var = this.f108485d;
        v10Var.f3734d.setVisibility(8);
        di5.a aVar = v10Var.f108614v;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v10 v10Var = this.f108485d;
        v10Var.f3734d.setVisibility(8);
        di5.a aVar = v10Var.f108614v;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
