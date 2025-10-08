package e55;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class i0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f218808d;

    /* renamed from: e */
    public final /* synthetic */ int f218809e;

    /* renamed from: f */
    public final /* synthetic */ int f218810f;

    /* renamed from: g */
    public final /* synthetic */ int f218811g;

    /* renamed from: h */
    public final /* synthetic */ int f218812h;

    /* renamed from: i */
    public final /* synthetic */ int f218813i;

    /* renamed from: m */
    public final /* synthetic */ int f218814m;

    public i0(c1 c1Var, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17) {
        this.f218808d = c1Var;
        this.f218809e = i16;
        this.f218810f = i17;
        this.f218811g = i18;
        this.f218812h = i19;
        this.f218813i = i26;
        this.f218814m = i27;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f218808d.d().setOutlineProvider(new h0(this.f218809e, it.getAnimatedFraction(), this.f218810f, this.f218811g, this.f218812h, this.f218813i, this.f218814m, 0.5f, 0.0f, this.f218808d));
    }
}
