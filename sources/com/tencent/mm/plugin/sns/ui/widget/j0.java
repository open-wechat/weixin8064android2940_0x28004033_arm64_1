package com.tencent.mm.plugin.sns.ui.widget;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdLandingPageFloatView f161307d;

    public j0(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        this.f161307d = snsAdLandingPageFloatView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$1");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SnsAdLandingPageFloatView snsAdLandingPageFloatView = this.f161307d;
        SnsAdLandingPageFloatView.a(snsAdLandingPageFloatView).setScaleX(fFloatValue);
        SnsAdLandingPageFloatView.a(snsAdLandingPageFloatView).setScaleY(fFloatValue);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$1");
    }
}
