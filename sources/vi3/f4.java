package vi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class f4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f382540d;

    public f4(m4 m4Var) {
        this.f382540d = m4Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
        m4 m4Var = this.f382540d;
        li3.a.I3(m4Var.f382626d, 12, 4, null, 4, null);
        li3.a.I3(m4Var.f382626d, 16, 0, null, 4, null);
    }
}
