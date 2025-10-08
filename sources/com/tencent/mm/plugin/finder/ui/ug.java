package com.tencent.mm.plugin.finder.ui;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes6.dex */
public final class ug implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingsUI f122163d;

    public ug(FinderSettingsUI finderSettingsUI) {
        this.f122163d = finderSettingsUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        FinderSettingsUI finderSettingsUI = this.f122163d;
        finderSettingsUI.f = i16;
        ea.i iVarK = finderSettingsUI.L6().f429187b.k(i16);
        if (iVarK != null) {
            iVarK.b();
        }
        ((SettingFragment) finderSettingsUI.g.get(i16)).f0();
    }
}
