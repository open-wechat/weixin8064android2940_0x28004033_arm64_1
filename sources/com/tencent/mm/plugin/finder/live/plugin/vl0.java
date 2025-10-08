package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes3.dex */
public final class vl0 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f108755d;

    /* renamed from: e, reason: collision with root package name */
    public final List f108756e;

    /* renamed from: f, reason: collision with root package name */
    public final List f108757f;

    public vl0(Context context, List views, List titles) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(views, "views");
        kotlin.jvm.internal.o.g(titles, "titles");
        this.f108755d = context;
        this.f108756e = views;
        this.f108757f = titles;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(object, "object");
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f108756e.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        return (CharSequence) this.f108757f.get(i16);
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        View view = (View) this.f108756e.get(i16);
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object object) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(object, "object");
        return kotlin.jvm.internal.o.b(view, object);
    }
}
