package com.tencent.mm.plugin.ting.uic;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class r extends k75.a {

    /* renamed from: d */
    public final /* synthetic */ p74.b f164829d;

    /* renamed from: e */
    public final /* synthetic */ z f164830e;

    public r(p74.b bVar, z zVar) {
        this.f164829d = bVar;
        this.f164830e = zVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        z zVar = this.f164830e;
        zVar.f164845o = false;
        p74.b bVar = this.f164829d;
        if (bVar != null) {
            bVar.a();
        }
        p74.b bVar2 = zVar.f164843m;
        if (bVar2 != null) {
            bVar2.a();
        }
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.S(1.0f);
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        z zVar = this.f164830e;
        zVar.f164845o = false;
        p74.b bVar = this.f164829d;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
        p74.b bVar2 = zVar.f164843m;
        if (bVar2 != null) {
            bVar2.onAnimationEnd();
        }
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.S(1.0f);
        }
        zVar.F3(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        p74.b bVar = this.f164829d;
        if (bVar != null) {
            bVar.onAnimationStart();
        }
        z zVar = this.f164830e;
        p74.b bVar2 = zVar.f164843m;
        if (bVar2 != null) {
            bVar2.onAnimationStart();
        }
        zVar.f164845o = true;
    }
}
