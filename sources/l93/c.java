package l93;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class c extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f296844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f296845e;

    public c(d dVar, float f16) {
        this.f296844d = dVar;
        this.f296845e = f16;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f296844d.b(this.f296845e);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f296844d.b(this.f296845e);
    }
}
