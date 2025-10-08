package ii1;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f270214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f270215e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f270216f;

    public j(boolean z16, z zVar, Integer num) {
        this.f270214d = z16;
        this.f270215e = zVar;
        this.f270216f = num;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (this.f270214d) {
            a0.b(this.f270215e, true, (int) fFloatValue, null, this.f270216f, false, false, false, 32, null);
        } else {
            a0.a(this.f270215e, false, (int) fFloatValue, null, this.f270216f, false, false, false, 32, null);
        }
    }
}
