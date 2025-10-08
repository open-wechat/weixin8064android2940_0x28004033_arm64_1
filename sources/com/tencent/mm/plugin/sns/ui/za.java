package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes12.dex */
public class za implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesScrollView f161806d;

    public za(SnsAdNativeLandingPagesScrollView snsAdNativeLandingPagesScrollView) {
        this.f161806d = snsAdNativeLandingPagesScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView$1");
        SnsAdNativeLandingPagesScrollView snsAdNativeLandingPagesScrollView = this.f161806d;
        int scrollY = snsAdNativeLandingPagesScrollView.getScrollY();
        com.tencent.mm.sdk.platformtools.m2.s("SnsAdNativeLandingPagesScrollView", "1 middlePos %d, newPos %d", Integer.valueOf(SnsAdNativeLandingPagesScrollView.w(snsAdNativeLandingPagesScrollView)), Integer.valueOf(scrollY));
        if (scrollY != SnsAdNativeLandingPagesScrollView.w(snsAdNativeLandingPagesScrollView)) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
            System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        }
        if (SnsAdNativeLandingPagesScrollView.w(snsAdNativeLandingPagesScrollView) - scrollY == 0) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
            SnsAdNativeLandingPagesScrollView.w(snsAdNativeLandingPagesScrollView);
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
            snsAdNativeLandingPagesScrollView.getClass();
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        }
        int scrollY2 = snsAdNativeLandingPagesScrollView.getScrollY();
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        snsAdNativeLandingPagesScrollView.K = scrollY2;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        com.tencent.mm.sdk.platformtools.m2.s("SnsAdNativeLandingPagesScrollView", "2 middlePos %d, newPos %d", Integer.valueOf(SnsAdNativeLandingPagesScrollView.w(snsAdNativeLandingPagesScrollView)), Integer.valueOf(scrollY));
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        Runnable runnable = snsAdNativeLandingPagesScrollView.M;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView");
        snsAdNativeLandingPagesScrollView.postDelayed(runnable, snsAdNativeLandingPagesScrollView.L);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesScrollView$1");
    }
}
