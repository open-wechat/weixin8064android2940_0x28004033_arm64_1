package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class b4 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ t4 f106049d;

    public b4(t4 t4Var) {
        this.f106049d = t4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        t4 t4Var = this.f106049d;
        t4.t1(t4Var, false);
        t4Var.f108361r1.f();
    }
}
