package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class l8 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o8 f107289d;

    public l8(o8 o8Var) {
        this.f107289d = o8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        o8 o8Var = this.f107289d;
        o8Var.f3734d.setVisibility(8);
        if (o8Var.s1()) {
            return;
        }
        aj0.c.e(o8Var.f107696p, aj0.b.Z3, null, 2, null);
    }
}
