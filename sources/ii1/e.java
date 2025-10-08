package ii1;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f270197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f270198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f270199f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f270200g;

    public e(boolean z16, z zVar, Integer num, boolean z17) {
        this.f270197d = z16;
        this.f270198e = zVar;
        this.f270199f = num;
        this.f270200g = z17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (this.f270197d) {
            a0.b(this.f270198e, true, (int) fFloatValue, null, this.f270199f, false, this.f270200g, false, 64, null);
        } else {
            a0.a(this.f270198e, false, (int) fFloatValue, null, this.f270199f, false, this.f270200g, false, 64, null);
        }
    }
}
