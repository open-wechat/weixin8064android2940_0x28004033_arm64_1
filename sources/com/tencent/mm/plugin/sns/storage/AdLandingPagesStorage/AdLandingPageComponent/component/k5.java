package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView;

/* loaded from: classes4.dex */
public class k5 implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ r5 f155582d;

    /* renamed from: e */
    public final /* synthetic */ s5 f155583e;

    public k5(s5 s5Var, r5 r5Var) {
        this.f155583e = s5Var;
        this.f155582d = r5Var;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        SnsMethodCalculate.markStartTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$1");
        SnsMethodCalculate.markEndTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$1");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$1");
        ViewPagerControlView viewPagerControlView = this.f155583e.f155752u;
        viewPagerControlView.getClass();
        SnsMethodCalculate.markStartTimeMs("setPage", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        int i18 = viewPagerControlView.f161101e;
        if (i16 > i18) {
            SnsMethodCalculate.markEndTimeMs("setPage", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        } else {
            if (i16 < 1) {
                viewPagerControlView.f161115v = 1;
            } else if (i16 == i18) {
                viewPagerControlView.f161115v = 2;
            } else {
                viewPagerControlView.f161115v = 0;
            }
            viewPagerControlView.f161113t = i16;
            viewPagerControlView.f161114u = f16;
            viewPagerControlView.invalidate();
            SnsMethodCalculate.markEndTimeMs("setPage", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        }
        SnsMethodCalculate.markEndTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$1");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        SnsMethodCalculate.markStartTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageGroupListComponent", "onPageSelected %d", Integer.valueOf(i16));
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        s5 s5Var = this.f155583e;
        s5Var.f155754w = i16;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        SnsMethodCalculate.markStartTimeMs("getViewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        boolean z16 = s5Var.f155312m;
        SnsMethodCalculate.markEndTimeMs("getViewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (z16) {
            r5 r5Var = this.f155582d;
            r5Var.d(i16);
            r5Var.c(i16);
        }
        SnsMethodCalculate.markEndTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$1");
    }
}
