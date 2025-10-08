package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AutoPlayViewPager f161225d;

    public y0(AutoPlayViewPager autoPlayViewPager) {
        this.f161225d = autoPlayViewPager;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager$2");
        super.onAnimationEnd(animator);
        AutoPlayViewPager autoPlayViewPager = this.f161225d;
        if (autoPlayViewPager.isFakeDragging()) {
            autoPlayViewPager.endFakeDrag();
            autoPlayViewPager.mLastOffset = 0;
            autoPlayViewPager.startAutoPlay();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager$2");
    }
}
