package com.tencent.mm.plugin.finder.ui.fav;

import android.view.View;
import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class i0 extends po2.l {
    @Override // po2.l, po2.a0
    public void c(Window window) {
        TabLayout tabLayout;
        ViewPager viewPager;
        HardTouchableLayout hardTouchableLayout;
        kotlin.jvm.internal.o.g(window, "window");
        View viewFindViewById = window.findViewById(R.id.f42314th4);
        HardTouchableLayout hardTouchableLayout2 = null;
        if (viewFindViewById == null || (tabLayout = (TabLayout) viewFindViewById.findViewById(R.id.th6)) == null) {
            m2.e("Finder.FinderTabUIC", "alignTabLayout is null!", null);
            tabLayout = null;
        }
        this.f329216a = tabLayout;
        if (viewFindViewById == null || (viewPager = (ViewPager) viewFindViewById.findViewById(R.id.th7)) == null) {
            m2.e("Finder.FinderTabUIC", "fragmentViewPager is null!", null);
            viewPager = null;
        }
        this.f329218c = viewPager;
        if (viewFindViewById == null || (hardTouchableLayout = (HardTouchableLayout) viewFindViewById.findViewById(R.id.f42315th5)) == null) {
            m2.e("Finder.FinderTabUIC", "layoutContainer is null!", null);
        } else {
            hardTouchableLayout2 = hardTouchableLayout;
        }
        this.f329217b = hardTouchableLayout2;
    }

    @Override // po2.a0
    public int d() {
        return R.id.f42314th4;
    }

    @Override // po2.l, po2.a0
    public int getLayoutId() {
        return R.layout.f45096e64;
    }
}
