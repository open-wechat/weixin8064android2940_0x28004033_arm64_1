package fo3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;

/* loaded from: classes13.dex */
public final class g0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f232395d;

    /* renamed from: e */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232396e;

    public g0(boolean z16, ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232395d = z16;
        this.f232396e = scanCodeProductMergeMaskView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f232395d) {
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ScanProductMaskDecorView scanProductMaskDecorView = this.f232396e.f150361u1;
            if (scanProductMaskDecorView != null) {
                scanProductMaskDecorView.setAlpha(1.0f - fFloatValue);
            } else {
                kotlin.jvm.internal.o.o("scanProductListView");
                throw null;
            }
        }
    }
}
