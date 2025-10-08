package he2;

import android.animation.Animator;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f260859d;

    /* renamed from: e */
    public final /* synthetic */ Continuation f260860e;

    public o(kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f260859d = c0Var;
        this.f260860e = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b0.g(this.f260859d, this.f260860e, true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b0.g(this.f260859d, this.f260860e, true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
