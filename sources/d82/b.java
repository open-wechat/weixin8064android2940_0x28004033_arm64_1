package d82;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import kotlin.jvm.internal.c0;

/* loaded from: classes7.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ c f208978d;

    /* renamed from: e */
    public final /* synthetic */ float f208979e;

    /* renamed from: f */
    public final /* synthetic */ float f208980f;

    /* renamed from: g */
    public final /* synthetic */ c0 f208981g;

    /* renamed from: h */
    public final /* synthetic */ c0 f208982h;

    public b(c cVar, float f16, float f17, c0 c0Var, c0 c0Var2) {
        this.f208978d = cVar;
        this.f208979e = f16;
        this.f208980f = f17;
        this.f208981g = c0Var;
        this.f208982h = c0Var2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        boolean z16 = this.f208981g.f292771d;
        boolean z17 = this.f208982h.f292771d;
        ImageView imageView = this.f208978d.f208984t;
        if (imageView != null) {
            if (z16) {
                imageView.setScaleX(1.0f - ((1.0f - this.f208979e) * fFloatValue));
            }
            if (z17) {
                imageView.setScaleY(1.0f - (fFloatValue * (1.0f - this.f208980f)));
            }
        }
    }
}
