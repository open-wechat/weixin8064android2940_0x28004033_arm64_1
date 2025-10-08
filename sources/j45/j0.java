package j45;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class j0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f276822d;

    public j0(kotlin.jvm.internal.f0 f0Var) {
        this.f276822d = f0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f276822d.f292775d++;
        System.currentTimeMillis();
    }
}
