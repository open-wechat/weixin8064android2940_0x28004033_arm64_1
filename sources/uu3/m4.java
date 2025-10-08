package uu3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes2.dex */
public final class m4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f375913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f375914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f375915f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f375916g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f375917h;

    public m4(View view, double d16, double d17, double d18, double d19) {
        this.f375913d = view;
        this.f375914e = d16;
        this.f375915f = d17;
        this.f375916g = d18;
        this.f375917h = d19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator value) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processScaleAnimation$1");
        kotlin.jvm.internal.o.g(value, "value");
        SnsMethodCalculate.markStartTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        Object animatedValue = value.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = (f16 != null ? f16.floatValue() : 0.0f) / 100.0f;
        double d16 = 1 - fFloatValue;
        double d17 = fFloatValue;
        float f17 = (float) ((this.f375914e * d16) + (this.f375915f * d17));
        View view = this.f375913d;
        view.setScaleX(f17);
        view.setScaleY((float) ((d16 * this.f375916g) + (d17 * this.f375917h)));
        SnsMethodCalculate.markStartTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processScaleAnimation$1");
    }
}
