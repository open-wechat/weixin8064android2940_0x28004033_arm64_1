package com.tencent.mm.plugin.finder.live.widget;

import android.view.KeyEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class ik implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveInfiniteLoopView f112095d;

    public ik(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        this.f112095d = finderLiveInfiniteLoopView;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = this.f112095d;
        if (i16 == 1 || i16 == 2) {
            finderLiveInfiniteLoopView.h();
            return;
        }
        FinderLiveViewPager finderLiveViewPager = finderLiveInfiniteLoopView.f111141f;
        if (finderLiveViewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        int currentItem = finderLiveViewPager.getCurrentItem();
        if (finderLiveInfiniteLoopView.e()) {
            if (currentItem == finderLiveInfiniteLoopView.f111147o.size() - 1) {
                finderLiveInfiniteLoopView.f111143h.post(new fk(finderLiveInfiniteLoopView));
            } else if (currentItem == 0) {
                finderLiveInfiniteLoopView.f111144i.post(new gk(finderLiveInfiniteLoopView));
            }
        }
        finderLiveInfiniteLoopView.g();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f112095d.f111139d, "[onPageScrolled] position:" + i16 + ", positionOffset:" + f16 + ", positionOffsetPixels:" + i17 + ", ", null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = this.f112095d;
        Iterator it = finderLiveInfiniteLoopView.f111147o.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                if (i16 == finderLiveInfiniteLoopView.f111147o.size() - 2) {
                    FinderLiveInfiniteLoopView.b(finderLiveInfiniteLoopView);
                    return;
                } else {
                    if (i16 == 1) {
                        FinderLiveInfiniteLoopView.a(finderLiveInfiniteLoopView);
                        return;
                    }
                    return;
                }
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            KeyEvent.Callback callback = (View) next;
            jk jkVar = callback instanceof jk ? (jk) callback : null;
            if (jkVar != null) {
                jkVar.i(i17 == i16);
            }
            i17 = i18;
        }
    }
}
