package rr2;

import android.animation.Animator;
import kotlin.jvm.internal.o;
import vd4.p1;

/* loaded from: classes13.dex */
public final class i extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f348740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f348741e;

    public i(m mVar, di5.l lVar) {
        this.f348740d = mVar;
        this.f348741e = lVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        int i16 = m.F1;
        p1 p1Var = this.f348740d.f166323f;
        if (p1Var != null) {
            p1Var.i(false);
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        b(animation);
        int i16 = m.F1;
        p1 p1Var = this.f348740d.f166323f;
        if (p1Var != null) {
            p1Var.i(false);
        }
        this.f348741e.invoke(Boolean.TRUE);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        super.onAnimationStart(animation);
    }
}
