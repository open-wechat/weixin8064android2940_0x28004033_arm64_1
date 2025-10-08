package rr2;

import android.animation.Animator;
import kotlin.jvm.internal.o;
import vd4.p1;

/* loaded from: classes13.dex */
public final class k extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f348746d;

    public k(m mVar) {
        this.f348746d = mVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        p1 p1Var = this.f348746d.f166323f;
        if (p1Var != null) {
            p1Var.i(false);
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        b(animation);
        p1 p1Var = this.f348746d.f166323f;
        if (p1Var != null) {
            p1Var.i(false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        super.onAnimationStart(animation);
    }
}
