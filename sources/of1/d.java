package of1;

import android.animation.Animator;
import bv4.n0;
import vt.i0;
import wt.a0;
import wt.e0;
import zh1.x;

/* loaded from: classes9.dex */
public final class d extends k75.a {

    /* renamed from: d */
    public final /* synthetic */ jf1.b f319262d;

    /* renamed from: e */
    public final /* synthetic */ j f319263e;

    public d(jf1.b bVar, j jVar) {
        this.f319262d = bVar;
        this.f319263e = jVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        j jVar = this.f319263e;
        jVar.f319275m = false;
        jf1.b bVar = this.f319262d;
        if (bVar != null) {
            bVar.a();
        }
        jf1.b bVar2 = jVar.f319273h;
        if (bVar2 != null) {
            bVar2.a();
        }
        x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        if (xVarDa != null) {
            xVarDa.S(1.0f);
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        j jVar = this.f319263e;
        jVar.f319275m = false;
        jf1.b bVar = this.f319262d;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
        jf1.b bVar2 = jVar.f319273h;
        if (bVar2 != null) {
            bVar2.onAnimationEnd();
        }
        x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        if (xVarDa != null) {
            xVarDa.S(1.0f);
        }
        a0 a0VarD3 = jVar.D3();
        if (a0VarD3 != null) {
            ((bi1.a0) a0VarD3).f16238r = true;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        jf1.b bVar = this.f319262d;
        if (bVar != null) {
            bVar.onAnimationStart();
        }
        j jVar = this.f319263e;
        jf1.b bVar2 = jVar.f319273h;
        if (bVar2 != null) {
            bVar2.onAnimationStart();
        }
        jVar.f319275m = true;
    }
}
