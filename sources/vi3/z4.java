package vi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class z4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f382813d;

    public z4(i5 i5Var) {
        this.f382813d = i5Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
        i5 i5Var = this.f382813d;
        li3.a.I3(i5Var.f382570d, 14, 4, null, 4, null);
        li3.a.I3(i5Var.f382570d, 16, 0, null, 4, null);
    }
}
