package bk2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f16729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f16730e;

    public j1(kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f16729d = c0Var;
        this.f16730e = continuation;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.c0 c0Var = this.f16729d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f16730e.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
