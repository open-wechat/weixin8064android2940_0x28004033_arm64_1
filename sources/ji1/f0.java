package ji1;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class f0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f280177d;

    public f0(di5.l lVar) {
        this.f280177d = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f280177d.invoke(Float.valueOf(it.getAnimatedFraction()));
    }
}
