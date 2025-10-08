package uu3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class l4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f375893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f375894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f375895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f375896g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f375897h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f375898i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ double f375899m;

    public l4(View view, double d16, double d17, double d18, double d19, double d26, double d27) {
        this.f375893d = view;
        this.f375894e = d16;
        this.f375895f = d17;
        this.f375896g = d18;
        this.f375897h = d19;
        this.f375898i = d26;
        this.f375899m = d27;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator value) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processRotateAnimation$1");
        kotlin.jvm.internal.o.g(value, "value");
        SnsMethodCalculate.markStartTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        Object animatedValue = value.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = (f16 != null ? f16.floatValue() : 0.0f) / 100.0f;
        double d16 = 1 - fFloatValue;
        double d17 = fFloatValue;
        float f17 = (float) ((this.f375894e * d16) + (this.f375895f * d17));
        View view = this.f375893d;
        view.setRotationX(f17);
        view.setRotationY((float) ((this.f375896g * d16) + (this.f375897h * d17)));
        view.setRotation((float) ((d16 * this.f375898i) + (d17 * this.f375899m)));
        SnsMethodCalculate.markStartTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processRotateAnimation$1");
    }
}
