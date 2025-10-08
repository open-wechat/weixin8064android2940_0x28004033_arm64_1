package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes3.dex */
public final class hk extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveInfiniteLoopView f111991d;

    public hk(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        this.f111991d = finderLiveInfiniteLoopView;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(object, "object");
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(ViewGroup container) {
        kotlin.jvm.internal.o.g(container, "container");
        finishUpdate((View) container);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f111991d.f111147o.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object object) {
        kotlin.jvm.internal.o.g(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        Object obj = this.f111991d.f111147o.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        View view = (View) obj;
        container.addView(view, new ViewPager.LayoutParams());
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View p06, Object p16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        return kotlin.jvm.internal.o.b(p06, p16);
    }
}
