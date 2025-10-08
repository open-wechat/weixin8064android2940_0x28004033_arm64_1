package uu3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes2.dex */
public final class n4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f375938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f375939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f375940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f375941g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f375942h;

    public n4(View view, float f16, float f17, float f18, float f19) {
        this.f375938d = view;
        this.f375939e = f16;
        this.f375940f = f17;
        this.f375941g = f18;
        this.f375942h = f19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator value) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processTransAnimation$1");
        kotlin.jvm.internal.o.g(value, "value");
        SnsMethodCalculate.markStartTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        Object animatedValue = value.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = (f16 != null ? f16.floatValue() : 0.0f) / 100.0f;
        float f17 = 1 - fFloatValue;
        float f18 = (this.f375939e * f17) + (this.f375940f * fFloatValue);
        View view = this.f375938d;
        view.setTranslationX(f18);
        view.setTranslationY((f17 * this.f375941g) + (fFloatValue * this.f375942h));
        SnsMethodCalculate.markStartTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processTransAnimation$1");
    }
}
