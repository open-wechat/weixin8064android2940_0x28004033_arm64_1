package fo3;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes7.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232407d;

    public i(ScanCodeMaskView scanCodeMaskView) {
        this.f232407d = scanCodeMaskView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanCodeMaskView scanCodeMaskView = this.f232407d;
        ImageView imageView = scanCodeMaskView.f150350w;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("scanLineImageView");
            throw null;
        }
        imageView.setTranslationY(fFloatValue);
        float fHeight = scanCodeMaskView.L.height() * scanCodeMaskView.f150348J;
        Rect rect = scanCodeMaskView.L;
        float f16 = fFloatValue - rect.top;
        if (f16 <= fHeight) {
            float f17 = 1.0f - ((fHeight - f16) / fHeight);
            ImageView imageView2 = scanCodeMaskView.f150350w;
            if (imageView2 != null) {
                imageView2.setAlpha(f17);
                return;
            } else {
                kotlin.jvm.internal.o.o("scanLineImageView");
                throw null;
            }
        }
        float f18 = 1;
        if (f16 < rect.height() * (f18 - scanCodeMaskView.f150348J)) {
            ImageView imageView3 = scanCodeMaskView.f150350w;
            if (imageView3 != null) {
                imageView3.setAlpha(1.0f);
                return;
            } else {
                kotlin.jvm.internal.o.o("scanLineImageView");
                throw null;
            }
        }
        float fHeight2 = 1.0f - ((f16 - (scanCodeMaskView.L.height() * (f18 - scanCodeMaskView.f150348J))) / fHeight);
        ImageView imageView4 = scanCodeMaskView.f150350w;
        if (imageView4 != null) {
            imageView4.setAlpha(fHeight2);
        } else {
            kotlin.jvm.internal.o.o("scanLineImageView");
            throw null;
        }
    }
}
