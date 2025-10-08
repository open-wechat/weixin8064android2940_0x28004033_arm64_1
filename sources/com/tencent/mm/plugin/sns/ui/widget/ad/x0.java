package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ AutoPlayViewPager f161219d;

    public x0(AutoPlayViewPager autoPlayViewPager) {
        this.f161219d = autoPlayViewPager;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager$1");
        AutoPlayViewPager autoPlayViewPager = this.f161219d;
        if (autoPlayViewPager.isFakeDragging()) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            autoPlayViewPager.fakeDragBy(autoPlayViewPager.mLastOffset - iIntValue);
            autoPlayViewPager.mLastOffset = iIntValue;
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager$1");
    }
}
