package ki1;

import android.animation.Animator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes13.dex */
public class u1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Animator.AnimatorListener f289866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f289867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f289868f;

    public u1(v1 v1Var, Animator.AnimatorListener animatorListener, h3 h3Var) {
        this.f289868f = v1Var;
        this.f289866d = animatorListener;
        this.f289867e = h3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f289866d;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f289866d;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animator);
        }
        long j16 = !ji1.w.a(this.f289868f.f289876a.f88175p) ? 0L : 200L;
        rd5.u0 u0Var = rd5.t0.f344539d;
        t1 t1Var = new t1(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(t1Var, j16, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f289866d;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f289866d;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animator);
        }
    }
}
