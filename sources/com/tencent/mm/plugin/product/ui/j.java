package com.tencent.mm.plugin.product.ui;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes12.dex */
public class j implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MallGalleryUI f144502d;

    public j(MallGalleryUI mallGalleryUI) {
        this.f144502d = mallGalleryUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public synchronized void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        MallGalleryUI mallGalleryUI = this.f144502d;
        mallGalleryUI.f144393i = i16;
        if (mallGalleryUI.f144394m) {
            mallGalleryUI.hideTitleView();
            mallGalleryUI.f144394m = false;
        }
    }
}
