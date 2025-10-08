package fo3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes7.dex */
public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232451d;

    public p(ScanCodeMaskView scanCodeMaskView) {
        this.f232451d = scanCodeMaskView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanCodeMaskView scanCodeMaskView = this.f232451d;
        int i16 = 0;
        for (Object obj : scanCodeMaskView.getSuccessMarkViewList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            View view = (View) obj;
            if (i16 < scanCodeMaskView.G) {
                view.setScaleX(fFloatValue);
                view.setScaleY(fFloatValue);
            }
            i16 = i17;
        }
    }
}
