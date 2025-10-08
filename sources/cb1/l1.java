package cb1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class l1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f21595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f21596e;

    public l1(q1 q1Var, kotlinx.coroutines.q qVar) {
        this.f21595d = q1Var;
        this.f21596e = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f21595d.f21649f.f21535a = 0;
        kotlinx.coroutines.q qVar = this.f21596e;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
    }
}
