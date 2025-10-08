package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import android.os.Parcel;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes12.dex */
public class o implements c4.s {
    @Override // c4.s
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        AdLandingViewPager.SavedState savedState = new AdLandingViewPager.SavedState(parcel, classLoader);
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        return savedState;
    }

    @Override // c4.s
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        AdLandingViewPager.SavedState[] savedStateArr = new AdLandingViewPager.SavedState[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$SavedState$1");
        return savedStateArr;
    }
}
