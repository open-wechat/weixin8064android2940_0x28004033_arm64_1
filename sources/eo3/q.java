package eo3;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes3.dex */
public final class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222528d;

    public q(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222528d = scanGoodsMaskView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = 15 + ((-15) * fFloatValue);
        ScanGoodsMaskView scanGoodsMaskView = this.f222528d;
        ImageView imageView = scanGoodsMaskView.f150303y;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("successDecorationView");
            throw null;
        }
        imageView.setRotation(360.0f - Math.abs(f16));
        ImageView imageView2 = scanGoodsMaskView.f150303y;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("successDecorationView");
            throw null;
        }
        imageView2.setAlpha(fFloatValue);
        LinearLayout linearLayout = scanGoodsMaskView.H;
        if (linearLayout != null) {
            linearLayout.setAlpha(1.0f - fFloatValue);
        } else {
            kotlin.jvm.internal.o.o("customTipsContainer");
            throw null;
        }
    }
}
