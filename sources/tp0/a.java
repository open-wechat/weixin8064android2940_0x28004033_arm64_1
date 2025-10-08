package tp0;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.internal.o;
import vp0.d;

/* loaded from: classes6.dex */
public final class a extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f366447d;

    public a(List tabs) {
        o.g(tabs, "tabs");
        this.f366447d = tabs;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object any) {
        o.g(container, "container");
        o.g(any, "any");
        container.removeView((View) any);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f366447d.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        return ((d) this.f366447d.get(i16)).f385295a;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        o.g(container, "container");
        View view = ((d) this.f366447d.get(i16)).f385297c;
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object any) {
        o.g(view, "view");
        o.g(any, "any");
        return o.b(view, any);
    }
}
