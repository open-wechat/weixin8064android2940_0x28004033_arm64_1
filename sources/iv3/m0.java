package iv3;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f272877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f272878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272879f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272880g;

    public m0(float f16, q1 q1Var, int i16, int i17) {
        this.f272877d = f16;
        this.f272878e = q1Var;
        this.f272879f = i16;
        this.f272880g = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        float f17 = 1;
        float f18 = this.f272877d;
        float f19 = f18 + ((f17 - fFloatValue) * (f17 - f18));
        q1 q1Var = this.f272878e;
        FrameLayout frameLayoutE = q1Var.E();
        if (frameLayoutE != null) {
            frameLayoutE.setScaleX(f19);
        }
        q1Var.j();
        FrameLayout frameLayoutE2 = q1Var.E();
        if (frameLayoutE2 != null) {
            frameLayoutE2.getAlpha();
        }
        FrameLayout frameLayoutE3 = q1Var.E();
        if (frameLayoutE3 != null) {
            frameLayoutE3.setBackground(new ColorDrawable(x3.b.c(this.f272879f, this.f272880g, fFloatValue)));
        }
        float interpolation = fFloatValue < 0.2f ? uu3.p4.f375976a.d().getInterpolation(fFloatValue / 0.2f) : 1.0f;
        ViewGroup viewGroupF = q1Var.F();
        if (viewGroupF != null) {
            int childCount = viewGroupF.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroupF.getChildAt(i16);
                if (childAt != q1Var.E()) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(f17 - interpolation));
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
        FrameLayout frameLayoutE4 = q1Var.E();
        if (frameLayoutE4 != null) {
            frameLayoutE4.setAlpha(1.0f);
        }
        float interpolation2 = fFloatValue >= 0.2f ? uu3.p4.f375976a.d().getInterpolation((fFloatValue - 0.2f) / 0.8f) : fFloatValue < 0.2f ? 0.0f : 1.0f;
        ViewGroup viewGroupI = q1Var.I();
        if (viewGroupI != null) {
            viewGroupI.setAlpha(interpolation2);
        }
        q1Var.j();
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$1");
    }
}
