package oi4;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes3.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f320038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320039e;

    public m(ImageView imageView, MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320038d = imageView;
        this.f320039e = mMFTSImageRecognitionUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = this.f320038d;
        if (fFloatValue <= 0.1f) {
            imageView.setAlpha(10 * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            imageView.setAlpha((1.0f - fFloatValue) * 10);
        }
        imageView.setTranslationY(fFloatValue * (((Number) ((oh5.n) this.f320039e.f171625g).getValue()).intValue() - imageView.getHeight()));
    }
}
