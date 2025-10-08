package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class q4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f107923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f107924e;

    public q4(t4 t4Var, boolean z16) {
        this.f107923d = t4Var;
        this.f107924e = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        t4 t4Var = this.f107923d;
        t4Var.f3734d.setVisibility(8);
        t4Var.f108361r1.e();
        t4Var.f108363s1.c(false);
        t4Var.f108354l1.f112791a.setTranslationY(com.tencent.mm.ui.nk.b(r0.getContext()).y);
        t4Var.f108357p1.f112079a.setTranslationY(com.tencent.mm.ui.nk.b(r0.getContext()).y);
        t4Var.f108359q1.f112960a.setTranslationY(com.tencent.mm.ui.nk.b(r0.getContext()).y);
        t4Var.f108360r.setTranslationY(0.0f);
        if (this.f107924e) {
            ah0.v.V(new s4(t4Var));
        }
    }
}
