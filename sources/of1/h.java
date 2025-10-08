package of1;

import android.animation.Animator;
import wt.a0;

/* loaded from: classes9.dex */
public final class h extends k75.a {

    /* renamed from: d */
    public final /* synthetic */ j f319267d;

    public h(j jVar) {
        this.f319267d = jVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        j jVar = this.f319267d;
        jVar.f319274i = false;
        jVar.F3();
        jf1.b bVar = jVar.f319272g;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        j jVar = this.f319267d;
        jVar.f319274i = false;
        jVar.F3();
        jf1.b bVar = jVar.f319272g;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        j jVar = this.f319267d;
        jVar.f319274i = true;
        a0 a0VarD3 = jVar.D3();
        if (a0VarD3 != null) {
            ((bi1.a0) a0VarD3).Z1(true);
        }
        jf1.b bVar = jVar.f319272g;
        if (bVar != null) {
            bVar.onAnimationStart();
        }
    }
}
