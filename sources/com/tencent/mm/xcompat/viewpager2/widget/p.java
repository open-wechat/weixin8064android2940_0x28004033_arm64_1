package com.tencent.mm.xcompat.viewpager2.widget;

import android.view.View;
import h4.a0;

/* loaded from: classes14.dex */
public class p implements a0 {

    /* renamed from: a */
    public final /* synthetic */ s f201399a;

    public p(s sVar) {
        this.f201399a = sVar;
    }

    @Override // h4.a0
    public boolean a(View view, h4.s sVar) {
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = this.f201399a.f201405d;
        if (viewPager2.f201371x) {
            viewPager2.c(currentItem, true);
        }
        return true;
    }
}
