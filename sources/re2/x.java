package re2;

import android.animation.Animator;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class x implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f344624d;

    public x(c0 c0Var) {
        this.f344624d = c0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        c0 c0Var = this.f344624d;
        TextView textViewX = c0Var.x();
        if (textViewX != null) {
            textViewX.setVisibility(0);
        }
        c0Var.f344573r = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
