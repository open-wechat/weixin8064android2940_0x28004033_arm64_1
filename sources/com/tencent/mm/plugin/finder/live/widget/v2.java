package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class v2 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ z2 f113368d;

    public v2(z2 z2Var) {
        this.f113368d = z2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        z2 z2Var = this.f113368d;
        z2Var.f113749a.setAlpha(1.0f);
        z2Var.c(0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        z2 z2Var = this.f113368d;
        z2Var.f113749a.setAlpha(0.0f);
        z2Var.c(0);
    }
}
