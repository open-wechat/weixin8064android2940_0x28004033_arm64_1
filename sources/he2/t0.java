package he2;

import android.animation.Animator;
import android.widget.TextView;
import yc2.q3;

/* loaded from: classes3.dex */
public final class t0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f260890d;

    public t0(x0 x0Var) {
        this.f260890d = x0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        x0 x0Var = this.f260890d;
        x0Var.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        q3 q3Var = q3.F1;
        lf0.g gVar = new lf0.g();
        gVar.o("type", 1);
        gVar.h("hot_word", ((TextView) ((oh5.n) x0Var.f260914d).getValue()).getText());
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        x0.a(x0Var);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f260890d.f260911a.setVisibility(0);
    }
}
