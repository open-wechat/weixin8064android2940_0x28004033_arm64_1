package com.tencent.mm.plugin.finder.live.plugin;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes3.dex */
public final class ht implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f106910d;

    public ht(bu buVar) {
        this.f106910d = buVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        this.f106910d.A1(i16);
    }
}
