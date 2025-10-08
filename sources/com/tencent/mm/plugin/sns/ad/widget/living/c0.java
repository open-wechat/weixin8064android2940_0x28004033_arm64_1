package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.finder.live.widget.FinderLiveConfettiView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pp2.z6;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f153911d;

    public c0(d0 d0Var) {
        this.f153911d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$2$1");
        d0 d0Var = this.f153911d;
        FinderLivingAnimWrapper finderLivingAnimWrapper = d0Var.f153914e;
        int i16 = FinderLivingAnimWrapper.f153867o;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        boolean z16 = finderLivingAnimWrapper.f153875n;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        if (z16) {
            m2.j("FinderLivingAnimWrapper", "before startAnim, isDestroyed=true", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$2$1");
            return;
        }
        int width = d0Var.f153914e.getWidth();
        int height = d0Var.f153914e.getHeight();
        FinderLivingAnimWrapper finderLivingAnimWrapper2 = d0Var.f153914e;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        boolean z17 = finderLivingAnimWrapper2.f153871g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        if (!z17 || width <= 0 || height <= 0) {
            FinderLivingAnimWrapper finderLivingAnimWrapper3 = d0Var.f153914e;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
            boolean z18 = finderLivingAnimWrapper3.f153871g;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        } else {
            try {
                FinderLivingAnimWrapper finderLivingAnimWrapper4 = d0Var.f153914e;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                z6 z6Var = finderLivingAnimWrapper4.f153869e;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                FinderLivingAnimWrapper finderLivingAnimWrapper5 = d0Var.f153914e;
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                int i17 = finderLivingAnimWrapper5.f153873i;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                FinderLivingAnimWrapper finderLivingAnimWrapper6 = d0Var.f153914e;
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                int i18 = finderLivingAnimWrapper6.f153874m;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                FinderLiveConfettiView finderLiveConfettiView = (FinderLiveConfettiView) z6Var;
                finderLiveConfettiView.f111118p = width - i17;
                finderLiveConfettiView.f111119q = height - i18;
                FinderLivingAnimWrapper finderLivingAnimWrapper7 = d0Var.f153914e;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                z6 z6Var2 = finderLivingAnimWrapper7.f153869e;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                ((FinderLiveConfettiView) z6Var2).d();
            } catch (Throwable th6) {
                m2.e("FinderLivingAnimWrapper", "start exp=" + th6.toString(), null);
            }
            m2.j("FinderLivingAnimWrapper", "prepareIconAsynAndStart, startAnim, w=" + width + ", h=" + height, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$2$1");
    }
}
