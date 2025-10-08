package iv3;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f272866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f272868f;

    public l1(ImageView imageView, int i16, kotlin.jvm.internal.f0 f0Var) {
        this.f272866d = imageView;
        this.f272867e = i16;
        this.f272868f = f0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$2");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        ImageView imageView = this.f272866d;
        if (fFloatValue > 0.5f) {
            imageView.setAlpha(1 - uu3.p4.f375976a.d().getInterpolation((fFloatValue - 0.5f) / 0.5f));
        }
        uu3.p4 p4Var = uu3.p4.f375976a;
        SnsMethodCalculate.markStartTimeMs("getInterpolatorForContinuous", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Interpolator interpolator = (Interpolator) ((oh5.n) uu3.p4.f375981f).getValue();
        SnsMethodCalculate.markEndTimeMs("getInterpolatorForContinuous", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        float interpolation = interpolator.getInterpolation(fFloatValue);
        double d16 = this.f272867e;
        l lVar = q1.Y;
        double d17 = interpolation;
        imageView.setTranslationX((float) ((lVar.b() + d16) - ((lVar.a() + d16) * d17)));
        imageView.setTranslationY((float) (this.f272868f.f292775d - ((d17 * (lVar.a() + d16)) * lVar.c())));
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$2");
    }
}
