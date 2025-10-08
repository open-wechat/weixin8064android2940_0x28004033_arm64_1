package iv3;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class y0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f273101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f273102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f273103f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f273104g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f273105h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f273106i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ double f273107m;

    public y0(List list, int i16, ImageView imageView, int i17, List list2, float f16, double d16) {
        this.f273101d = list;
        this.f273102e = i16;
        this.f273103f = imageView;
        this.f273104g = i17;
        this.f273105h = list2;
        this.f273106i = f16;
        this.f273107m = d16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$2");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        float f17 = 1;
        List list = this.f273101d;
        int i16 = this.f273102e;
        float fFloatValue2 = f17 - (1000.0f / ((Number) list.get(i16)).floatValue());
        ImageView imageView = this.f273103f;
        if (fFloatValue > fFloatValue2) {
            imageView.setAlpha(f17 - uu3.p4.f375976a.d().getInterpolation((fFloatValue - fFloatValue2) / fFloatValue2));
        }
        uu3.p4 p4Var = uu3.p4.f375976a;
        SnsMethodCalculate.markStartTimeMs("getInterpolatorForContinuous", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Interpolator interpolator = (Interpolator) ((oh5.n) uu3.p4.f375981f).getValue();
        SnsMethodCalculate.markEndTimeMs("getInterpolatorForContinuous", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        double interpolation = interpolator.getInterpolation(fFloatValue);
        double d16 = this.f273104g;
        l lVar = q1.Y;
        double dB = interpolation * (d16 + lVar.b() + ((Number) this.f273105h.get(i16)).doubleValue() + lVar.a());
        imageView.setTranslationX((float) (this.f273106i - dB));
        imageView.setTranslationY((float) (this.f273107m - (dB * lVar.c())));
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1$2");
    }
}
