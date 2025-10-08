package cy4;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public final /* synthetic */ class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f206902d;

    public x(di5.l function) {
        kotlin.jvm.internal.o.g(function, "function");
        this.f206902d = function;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final /* synthetic */ void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f206902d.invoke(valueAnimator);
    }
}
