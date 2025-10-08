package vi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class t2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f382724d;

    public t2(e3 e3Var) {
        this.f382724d = e3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
        e3 e3Var = this.f382724d;
        li3.a.I3(e3Var.f382512d, 13, 4, null, 4, null);
        li3.a.I3(e3Var.f382512d, 16, 0, null, 4, null);
    }
}
