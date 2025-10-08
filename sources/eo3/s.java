package eo3;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.jsapi.media.g6;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f222531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f222532f;

    public s(ScanGoodsMaskView scanGoodsMaskView, boolean z16, boolean z17) {
        this.f222530d = scanGoodsMaskView;
        this.f222531e = z16;
        this.f222532f = z17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanGoodsMaskView scanGoodsMaskView = this.f222530d;
        View view = scanGoodsMaskView.f150305z;
        if (view == null) {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.5f - (fFloatValue * 0.5f)));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$animateHideBlurView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$animateHideBlurView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (this.f222531e) {
            ImageView imageView = scanGoodsMaskView.B;
            if (imageView == null) {
                kotlin.jvm.internal.o.o(g6.NAME);
                throw null;
            }
            imageView.setAlpha(1.0f - fFloatValue);
        }
        if (this.f222532f) {
            ImageView imageView2 = scanGoodsMaskView.A;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("bottomBlurView");
                throw null;
            }
            imageView2.setAlpha(1.0f - fFloatValue);
        }
        if (scanGoodsMaskView.E) {
            LinearLayout linearLayout = scanGoodsMaskView.H;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("customTipsContainer");
                throw null;
            }
            linearLayout.setAlpha(fFloatValue);
        }
        View view2 = scanGoodsMaskView.f150305z;
        if (view2 != null) {
            view2.getAlpha();
        } else {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
    }
}
