package pn2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class j0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ l0 f329028d;

    /* renamed from: e */
    public final /* synthetic */ h3 f329029e;

    /* renamed from: f */
    public final /* synthetic */ View f329030f;

    /* renamed from: g */
    public final /* synthetic */ ViewPropertyAnimator f329031g;

    public j0(l0 l0Var, h3 h3Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f329028d = l0Var;
        this.f329029e = h3Var;
        this.f329030f = view;
        this.f329031g = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        onAnimationEnd(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        kr.l.a(this.f329030f);
        this.f329031g.setListener(null);
        l0 l0Var = this.f329028d;
        h3 h3Var = this.f329029e;
        l0Var.h(h3Var);
        l0Var.f293698o.remove(h3Var);
        l0Var.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f329028d.getClass();
    }
}
