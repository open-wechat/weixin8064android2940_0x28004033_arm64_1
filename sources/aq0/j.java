package aq0;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import ph5.n0;

/* loaded from: classes9.dex */
public final class j extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f8693d;

    public j(List tabs) {
        kotlin.jvm.internal.o.g(tabs, "tabs");
        this.f8693d = tabs;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object any) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(any, "any");
        container.removeView((View) any);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f8693d.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        dq0.c cVar = (dq0.c) n0.Y(this.f8693d, i16);
        if (cVar != null) {
            return cVar.f215425a;
        }
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        View view = ((dq0.c) this.f8693d.get(i16)).f215427c;
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object any) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(any, "any");
        return kotlin.jvm.internal.o.b(view, any);
    }
}
