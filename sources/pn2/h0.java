package pn2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class h0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ i0 f329022d;

    /* renamed from: e */
    public final /* synthetic */ h3 f329023e;

    /* renamed from: f */
    public final /* synthetic */ View f329024f;

    /* renamed from: g */
    public final /* synthetic */ ViewPropertyAnimator f329025g;

    public h0(i0 i0Var, h3 h3Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f329022d = i0Var;
        this.f329023e = h3Var;
        this.f329024f = view;
        this.f329025g = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        onAnimationEnd(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        kr.l.a(this.f329024f);
        this.f329025g.setListener(null);
        i0 i0Var = this.f329022d;
        h3 h3Var = this.f329023e;
        i0Var.y(h3Var);
        i0Var.f293700q.remove(h3Var);
        i0Var.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f329022d.C(this.f329023e);
    }
}
