package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AutoPlayViewPager f161228d;

    public z0(AutoPlayViewPager autoPlayViewPager) {
        this.f161228d = autoPlayViewPager;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager$3");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AutoPlayViewPager autoPlayViewPager = this.f161228d;
        if (AutoPlayViewPager.access$000(autoPlayViewPager) != null) {
            ViewPagerControlView viewPagerControlViewAccess$000 = AutoPlayViewPager.access$000(autoPlayViewPager);
            viewPagerControlViewAccess$000.getClass();
            SnsMethodCalculate.markStartTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            viewPagerControlViewAccess$000.f161119z = fFloatValue;
            SnsMethodCalculate.markEndTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            AutoPlayViewPager.access$000(autoPlayViewPager).invalidate();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager$3");
    }
}
