package he2;

import android.animation.Animator;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f260888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f260889e;

    public t(kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f260888d = c0Var;
        this.f260889e = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.c0 c0Var = this.f260888d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f260889e.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.c0 c0Var = this.f260888d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f260889e.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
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
