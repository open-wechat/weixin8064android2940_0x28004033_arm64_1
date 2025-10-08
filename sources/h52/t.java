package h52;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class t implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f259151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f259152e;

    public t(x xVar, int i16) {
        this.f259151d = xVar;
        this.f259152e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        x xVar = this.f259151d;
        if (fFloatValue <= 0.1f) {
            ImageView imageView = xVar.f259166j;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("scanLine");
                throw null;
            }
            imageView.setAlpha(10 * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            ImageView imageView2 = xVar.f259166j;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("scanLine");
                throw null;
            }
            imageView2.setAlpha((1.0f - fFloatValue) * 10);
        }
        ImageView imageView3 = xVar.f259166j;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        imageView3.setTranslationY(fFloatValue * (this.f259152e - imageView3.getHeight()));
    }
}
