package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes14.dex */
public class l0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public boolean f7818d = false;

    /* renamed from: e */
    public final /* synthetic */ n0 f7819e;

    public l0(n0 n0Var) {
        this.f7819e = n0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f7818d = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f7818d) {
            this.f7818d = false;
            return;
        }
        n0 n0Var = this.f7819e;
        if (((Float) n0Var.F.getAnimatedValue()).floatValue() == 0.0f) {
            n0Var.G = 0;
            n0Var.j(0);
        } else {
            n0Var.G = 2;
            n0Var.f7854y.invalidate();
        }
    }
}
