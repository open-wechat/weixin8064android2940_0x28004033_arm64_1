package e55;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class l0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f218831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f218833f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f218834g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f218835h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f218836i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f218837m;

    public l0(c1 c1Var, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17) {
        this.f218831d = c1Var;
        this.f218832e = i16;
        this.f218833f = i17;
        this.f218834g = i18;
        this.f218835h = i19;
        this.f218836i = i26;
        this.f218837m = i27;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f218831d.d().setOutlineProvider(new k0(this.f218832e, it.getAnimatedFraction(), this.f218833f, this.f218834g, this.f218835h, this.f218836i, this.f218837m, 0.0f, 0.5f, this.f218831d));
    }
}
