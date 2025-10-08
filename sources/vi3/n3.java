package vi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class n3 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y3 f382651d;

    public n3(y3 y3Var) {
        this.f382651d = y3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
        y3 y3Var = this.f382651d;
        li3.a.I3(y3Var.f382777d, 15, 4, null, 4, null);
        li3.a.I3(y3Var.f382777d, 16, 0, null, 4, null);
    }
}
