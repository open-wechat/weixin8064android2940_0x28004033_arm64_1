package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.live.view.FinderLiveWrapContentViewPager;

/* loaded from: classes3.dex */
public final class ci implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveWrapContentViewPager f111442d;

    public ci(FinderLiveWrapContentViewPager finderLiveWrapContentViewPager) {
        this.f111442d = finderLiveWrapContentViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws Resources.NotFoundException {
        this.f111442d.reMeasureCurrentPage(i16);
    }
}
