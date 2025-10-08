package pn2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class k0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ l0 f329034d;

    /* renamed from: e */
    public final /* synthetic */ h3 f329035e;

    /* renamed from: f */
    public final /* synthetic */ View f329036f;

    /* renamed from: g */
    public final /* synthetic */ ViewPropertyAnimator f329037g;

    public k0(l0 l0Var, h3 h3Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f329034d = l0Var;
        this.f329035e = h3Var;
        this.f329036f = view;
        this.f329037g = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        onAnimationEnd(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        kr.l.a(this.f329036f);
        this.f329037g.setListener(null);
        l0 l0Var = this.f329034d;
        h3 h3Var = this.f329035e;
        l0Var.y(h3Var);
        l0Var.f293700q.remove(h3Var);
        l0Var.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f329034d.C(this.f329035e);
    }
}
