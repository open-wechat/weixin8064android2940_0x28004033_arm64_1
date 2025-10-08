package xa3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f421990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f421991e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f421992f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f421993g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f421994h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f421995i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f421996m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f421997n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f421998o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ImageView f421999p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f422000q;

    public v(w wVar, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, ImageView imageView, boolean z16) {
        this.f421990d = wVar;
        this.f421991e = f16;
        this.f421992f = f17;
        this.f421993g = f18;
        this.f421994h = f19;
        this.f421995i = f26;
        this.f421996m = f27;
        this.f421997n = f28;
        this.f421998o = f29;
        this.f421999p = imageView;
        this.f422000q = z16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this.f421990d.getClass();
        float f16 = this.f421992f;
        float f17 = this.f421991e;
        float f18 = f17 + ((f16 - f17) * fFloatValue);
        float f19 = this.f421994h;
        float f26 = this.f421993g;
        float f27 = f26 + ((f19 - f26) * fFloatValue);
        float f28 = this.f421996m;
        float f29 = this.f421995i;
        float f36 = f29 + ((f28 - f29) * fFloatValue);
        float f37 = this.f421998o;
        float f38 = this.f421997n;
        float f39 = f38 + ((f37 - f38) * fFloatValue);
        float f46 = 1.0f - fFloatValue;
        ImageView imageView = this.f421999p;
        imageView.setX(f18);
        imageView.setY(f27);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = (int) f36;
        layoutParams.height = (int) f39;
        imageView.setLayoutParams(layoutParams);
        if (this.f422000q) {
            imageView.setAlpha(f46);
        }
    }
}
