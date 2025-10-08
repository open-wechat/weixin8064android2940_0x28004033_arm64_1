package k75;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public abstract class a extends AnimatorListenerAdapter {
    public void a(Animator animator) {
        if (animator != null) {
            super.onAnimationCancel(animator);
        }
    }

    public void b(Animator animator) {
        if (animator != null) {
            super.onAnimationEnd(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        a(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        b(animation);
    }
}
