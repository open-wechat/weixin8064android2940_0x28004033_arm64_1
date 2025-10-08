package com.tencent.mm.ui;

import android.graphics.Matrix;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes9.dex */
public class o implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumUI f196265d;

    public o(AlbumUI albumUI) {
        this.f196265d = albumUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        DoubleTabView doubleTabView = this.f196265d.f184962e;
        float f17 = doubleTabView.f185036d * (i16 + f16);
        Matrix matrix = doubleTabView.f185041i;
        matrix.setTranslate(f17, 0.0f);
        doubleTabView.f185040h.setImageMatrix(matrix);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        AlbumUI albumUI = this.f196265d;
        albumUI.f184962e.setTo(i16);
        if (i16 == 0) {
            d24.d.f207628b.f57995d = 3L;
        } else {
            d24.d.f207628b.f57995d = 2L;
            if (albumUI.f184965h) {
                DoubleTabView doubleTabView = albumUI.f184962e;
                doubleTabView.f185048s = false;
                MMTabView mMTabView = doubleTabView.f185043n;
                if (mMTabView != null) {
                    mMTabView.f185341e.setVisibility(4);
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_STORY_NEED_DISPLAY_ALBUM_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
            }
        }
        d24.d.f207627a.b();
        if (!s44.r1.f() || i16 != 1) {
            albumUI.showOptionMenu(false);
            return;
        }
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ia(13L, albumUI.f184962e.f185048s ? "1" : "0");
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(37);
        albumUI.showOptionMenu(true);
    }
}
