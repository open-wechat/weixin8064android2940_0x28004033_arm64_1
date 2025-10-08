package g4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes12.dex */
public class c2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f235881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f235882e;

    public c2(b2 b2Var, e2 e2Var, View view) {
        this.f235881d = e2Var;
        this.f235882e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f235881d.a(this.f235882e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f235881d.b(this.f235882e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f235881d.c(this.f235882e);
    }
}
