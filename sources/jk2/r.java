package jk2;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes2.dex */
public final class r implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f280607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f280608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f280609f;

    public r(m0 m0Var, View view, View view2) {
        this.f280607d = m0Var;
        this.f280608e = view;
        this.f280609f = view2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f280607d.da(this.f280608e, this.f280609f);
    }
}
