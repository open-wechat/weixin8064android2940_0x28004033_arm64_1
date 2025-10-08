package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.animation.Animator;

/* loaded from: classes6.dex */
public final class z0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f177456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f177457e;

    public z0(a1 a1Var, boolean z16) {
        this.f177456d = a1Var;
        this.f177457e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a1 a1Var = this.f177456d;
        fd2.u uVar = (fd2.u) a1Var.f176927a;
        uVar.getClass();
        StringBuilder sb6 = new StringBuilder("[onTransitionEnd] isEnter=");
        boolean z16 = this.f177457e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictVideoTransition", sb6.toString(), null);
        if (!z16) {
            uVar.p();
        }
        a1Var.f176928b = false;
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
