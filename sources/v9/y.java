package v9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class y extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f380335d;

    public y(a0 a0Var) {
        this.f380335d = a0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        a0 a0Var = this.f380335d;
        if (a0Var.f380260b == animator) {
            a0Var.f380260b = null;
        }
    }
}
