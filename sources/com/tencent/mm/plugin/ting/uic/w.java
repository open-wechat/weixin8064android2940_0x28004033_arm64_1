package com.tencent.mm.plugin.ting.uic;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class w extends k75.a {

    /* renamed from: d */
    public final /* synthetic */ z f164834d;

    public w(z zVar) {
        this.f164834d = zVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        z zVar = this.f164834d;
        zVar.f164844n = false;
        zVar.I3();
        p74.b bVar = zVar.f164842i;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        z zVar = this.f164834d;
        zVar.f164844n = false;
        zVar.I3();
        p74.b bVar = zVar.f164842i;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        z zVar = this.f164834d;
        zVar.f164844n = true;
        wt.a0 a0VarE3 = zVar.E3();
        if (a0VarE3 != null) {
            ((bi1.a0) a0VarE3).Z1(true);
        }
        p74.b bVar = zVar.f164842i;
        if (bVar != null) {
            bVar.onAnimationStart();
        }
    }
}
