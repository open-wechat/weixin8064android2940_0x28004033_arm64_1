package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes12.dex */
public class h implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$1");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$1");
        int i16 = ((k) obj).f156049b - ((k) obj2).f156049b;
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$1");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$1");
        return i16;
    }
}
