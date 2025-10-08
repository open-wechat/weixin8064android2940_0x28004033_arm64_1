package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes12.dex */
public class p implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$ViewPositionComparator");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$ViewPositionComparator");
        AdLandingViewPager.LayoutParams layoutParams = (AdLandingViewPager.LayoutParams) ((View) obj).getLayoutParams();
        AdLandingViewPager.LayoutParams layoutParams2 = (AdLandingViewPager.LayoutParams) ((View) obj2).getLayoutParams();
        boolean z16 = layoutParams.f155996a;
        if (z16 != layoutParams2.f155996a) {
            i16 = z16 ? 1 : -1;
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$ViewPositionComparator");
        } else {
            i16 = layoutParams.f156000e - layoutParams2.f156000e;
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$ViewPositionComparator");
        }
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$ViewPositionComparator");
        return i16;
    }
}
