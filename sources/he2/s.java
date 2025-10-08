package he2;

import android.animation.Animator;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f260885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f260886e;

    public s(kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f260885d = c0Var;
        this.f260886e = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b0.m(this.f260885d, this.f260886e, true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b0.m(this.f260885d, this.f260886e, true);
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
