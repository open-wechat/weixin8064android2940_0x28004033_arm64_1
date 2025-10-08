package u83;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes9.dex */
public final class v extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f371540d;

    public v(a0 a0Var) {
        this.f371540d = a0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a0 a0Var = this.f371540d;
        AnimatorListenerAdapter animatorListenerAdapter = a0Var.f371480y;
        if (animatorListenerAdapter != null && animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animation);
        }
        a0Var.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f371540d.f371480y;
        if (animatorListenerAdapter == null || animatorListenerAdapter == null) {
            return;
        }
        animatorListenerAdapter.onAnimationStart(animation);
    }
}
