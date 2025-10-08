package fo3;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f232432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f232434f;

    public m(boolean z16, ScanCodeMaskView scanCodeMaskView, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f232432d = z16;
        this.f232433e = scanCodeMaskView;
        this.f232434f = animatorUpdateListener;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        boolean z16 = this.f232432d;
        ScanCodeMaskView scanCodeMaskView = this.f232433e;
        if (z16) {
            View myQrCodeButton = scanCodeMaskView.getMyQrCodeButton();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f - fFloatValue));
            Collections.reverse(arrayList);
            ie0.a.d(myQrCodeButton, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$runSuccessAnimator$1$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            myQrCodeButton.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(myQrCodeButton, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$runSuccessAnimator$1$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        int i16 = ScanCodeMaskView.f150347l1;
        TextView scanTips = scanCodeMaskView.getScanTips();
        if (scanTips != null) {
            scanTips.setAlpha(1.0f - fFloatValue);
        }
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f232434f;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(animation);
        }
        int i17 = 0;
        for (Object obj : scanCodeMaskView.getSuccessMarkViewList()) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            View view = (View) obj;
            if (i17 < scanCodeMaskView.G) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(fFloatValue));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$runSuccessAnimator$1$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$runSuccessAnimator$1$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setScaleX(fFloatValue);
                view.setScaleY(fFloatValue);
            }
            i17 = i18;
        }
        if (scanCodeMaskView.N) {
            TextView textView = scanCodeMaskView.A;
            if (textView == null) {
                kotlin.jvm.internal.o.o("multiCodeTips");
                throw null;
            }
            textView.setAlpha(fFloatValue);
        }
    }
}
