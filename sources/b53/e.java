package b53;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f12673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12674e;

    public e(ImageView imageView, int i16) {
        this.f12673d = imageView;
        this.f12674e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = this.f12673d;
        if (fFloatValue <= 0.1f) {
            imageView.setAlpha(10 * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            imageView.setAlpha((1.0f - fFloatValue) * 10);
        }
        imageView.setTranslationY(fFloatValue * (this.f12674e - imageView.getHeight()));
    }
}
