package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import android.content.res.Resources;
import android.database.DataSetObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes12.dex */
public class n extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdLandingViewPager f156054a;

    public n(AdLandingViewPager adLandingViewPager, h hVar) {
        this.f156054a = adLandingViewPager;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$PagerObserver");
        this.f156054a.i();
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$PagerObserver");
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onInvalidated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$PagerObserver");
        this.f156054a.i();
        SnsMethodCalculate.markEndTimeMs("onInvalidated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager$PagerObserver");
    }
}
