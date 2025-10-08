package fo3;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.jsapi.media.g6;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232354d;

    /* renamed from: e */
    public final /* synthetic */ boolean f232355e;

    /* renamed from: f */
    public final /* synthetic */ boolean f232356f;

    public a0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView, boolean z16, boolean z17) {
        this.f232354d = scanCodeProductMergeMaskView;
        this.f232355e = z16;
        this.f232356f = z17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232354d;
        View view = scanCodeProductMergeMaskView.f150356p1;
        if (view == null) {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.5f - (fFloatValue * 0.5f)));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$animateHideBlurView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$animateHideBlurView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (this.f232355e) {
            ImageView imageView = scanCodeProductMergeMaskView.f150358r1;
            if (imageView == null) {
                kotlin.jvm.internal.o.o(g6.NAME);
                throw null;
            }
            imageView.setAlpha(1.0f - fFloatValue);
        }
        if (this.f232356f) {
            ImageView imageView2 = scanCodeProductMergeMaskView.f150357q1;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("bottomBlurView");
                throw null;
            }
            imageView2.setAlpha(1.0f - fFloatValue);
        }
        View view2 = scanCodeProductMergeMaskView.f150356p1;
        if (view2 != null) {
            view2.getAlpha();
        } else {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
    }
}
