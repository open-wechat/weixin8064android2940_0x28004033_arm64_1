package com.tencent.mm.plugin.sns.ui;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class lc extends androidx.viewpager.widget.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f159725d;

    public lc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f159725d = snsAdNativeLandingPagesUI;
    }

    @Override // androidx.viewpager.widget.p, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        SnsMethodCalculate.markStartTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$4");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f159725d;
        ContentFragment contentFragmentQ7 = snsAdNativeLandingPagesUI.q7();
        contentFragmentQ7.getClass();
        SnsMethodCalculate.markStartTimeMs("setViewPagerScrollState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        contentFragmentQ7.f156024w = i16;
        SnsMethodCalculate.markEndTimeMs("setViewPagerScrollState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        boolean zY = false;
        Map map = snsAdNativeLandingPagesUI.f156954a3;
        if (i16 == 1) {
            for (int i17 = 0; i17 < snsAdNativeLandingPagesUI.f156970h.size(); i17++) {
                mx3.g0 g0Var = (mx3.g0) snsAdNativeLandingPagesUI.f156970h.get(i17);
                SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                Fragment fragment = (Fragment) ((HashMap) map).get(Integer.valueOf(g0Var.f307534f));
                if (fragment != null) {
                    ((ContentFragment) fragment).f0();
                }
            }
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.e(snsAdNativeLandingPagesUI.getContext());
        } else if (i16 == 0) {
            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            Fragment fragment2 = (Fragment) ((HashMap) map).get(Integer.valueOf(((mx3.g0) snsAdNativeLandingPagesUI.f156970h.get(SnsAdNativeLandingPagesUI.K6(snsAdNativeLandingPagesUI).getCurrentItem())).f307534f));
            if (fragment2 != null) {
                ContentFragment contentFragment = (ContentFragment) fragment2;
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                SnsMethodCalculate.markStartTimeMs("startPageArrowViewAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                SnsMethodCalculate.markStartTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = snsAdNativeLandingPagesUI.V1;
                if (yVar != null) {
                    zY = yVar.Y();
                    SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                } else {
                    SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                }
                if (!zY) {
                    contentFragment.e0();
                }
                SnsMethodCalculate.markEndTimeMs("startPageArrowViewAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$4");
    }

    @Override // androidx.viewpager.widget.p, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.e0 e0Var;
        SnsMethodCalculate.markStartTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$4");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f159725d;
        if (snsAdNativeLandingPagesUI.q7() != null) {
            ContentFragment contentFragmentQ7 = snsAdNativeLandingPagesUI.q7();
            contentFragmentQ7.getClass();
            SnsMethodCalculate.markStartTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            if (contentFragmentQ7.f156012h && (e0Var = contentFragmentQ7.f156010f) != null) {
                e0Var.e();
            }
            SnsMethodCalculate.markEndTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        }
        if (snsAdNativeLandingPagesUI.keyboardState() == 1) {
            snsAdNativeLandingPagesUI.hideVKB();
        }
        SnsMethodCalculate.markEndTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$4");
    }

    @Override // androidx.viewpager.widget.p, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        boolean zY;
        SnsMethodCalculate.markStartTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$4");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f159725d;
        snsAdNativeLandingPagesUI.hideVKB();
        for (int i17 = 0; i17 < snsAdNativeLandingPagesUI.f156970h.size(); i17++) {
            mx3.g0 g0Var = (mx3.g0) snsAdNativeLandingPagesUI.f156970h.get(i17);
            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            Map map = snsAdNativeLandingPagesUI.f156954a3;
            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            Fragment fragment = (Fragment) ((HashMap) map).get(Integer.valueOf(g0Var.f307534f));
            if (fragment != null) {
                if (i17 == i16) {
                    ContentFragment contentFragment = (ContentFragment) fragment;
                    SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("startPageArrowViewAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markStartTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = snsAdNativeLandingPagesUI.V1;
                    if (yVar != null) {
                        zY = yVar.Y();
                        SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                        zY = false;
                    }
                    if (!zY) {
                        contentFragment.e0();
                    }
                    SnsMethodCalculate.markEndTimeMs("startPageArrowViewAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                } else {
                    ((ContentFragment) fragment).f0();
                }
            }
        }
        snsAdNativeLandingPagesUI.l8();
        SnsMethodCalculate.markEndTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$4");
    }
}
