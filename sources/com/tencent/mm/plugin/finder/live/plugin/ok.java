package com.tencent.mm.plugin.finder.live.plugin;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes3.dex */
public final class ok implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107737d;

    public ok(rk rkVar) {
        this.f107737d = rkVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        this.f107737d.z1();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        rk rkVar = this.f107737d;
        rkVar.f108135u.post(new nk(rkVar, i16));
    }
}
