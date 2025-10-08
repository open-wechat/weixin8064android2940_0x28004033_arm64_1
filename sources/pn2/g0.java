package pn2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class g0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ i0 f329017d;

    /* renamed from: e */
    public final /* synthetic */ h3 f329018e;

    /* renamed from: f */
    public final /* synthetic */ View f329019f;

    /* renamed from: g */
    public final /* synthetic */ ViewPropertyAnimator f329020g;

    public g0(i0 i0Var, h3 h3Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f329017d = i0Var;
        this.f329018e = h3Var;
        this.f329019f = view;
        this.f329020g = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        onAnimationEnd(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        kr.l.a(this.f329019f);
        this.f329020g.setListener(null);
        i0 i0Var = this.f329017d;
        h3 h3Var = this.f329018e;
        i0Var.h(h3Var);
        i0Var.f293698o.remove(h3Var);
        i0Var.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f329017d.getClass();
    }
}
