package com.tencent.mm.xcompat.viewpager2.widget;

import android.view.View;
import h4.a0;

/* loaded from: classes14.dex */
public class q implements a0 {

    /* renamed from: a */
    public final /* synthetic */ s f201400a;

    public q(s sVar) {
        this.f201400a = sVar;
    }

    @Override // h4.a0
    public boolean a(View view, h4.s sVar) {
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = this.f201400a.f201405d;
        if (viewPager2.f201371x) {
            viewPager2.c(currentItem, true);
        }
        return true;
    }
}
