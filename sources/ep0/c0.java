package ep0;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public final class c0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f222582d;

    public c0(g0 g0Var) {
        this.f222582d = g0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f222582d.s4();
    }
}
