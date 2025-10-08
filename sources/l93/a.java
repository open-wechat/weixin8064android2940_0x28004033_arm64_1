package l93;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class a extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f296842d;

    public a(d dVar) {
        this.f296842d = dVar;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f296842d.a();
    }
}
