package ke2;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import wq4.rl;

/* loaded from: classes9.dex */
public final class a extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final List f288828d;

    /* renamed from: e */
    public final int f288829e;

    /* renamed from: f */
    public final SparseArray f288830f;

    public a(List tabs, int i16) {
        kotlin.jvm.internal.o.g(tabs, "tabs");
        this.f288828d = tabs;
        this.f288829e = i16;
        this.f288830f = new SparseArray();
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object any) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(any, "any");
        container.removeView((View) any);
        this.f288830f.remove(i16);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f288828d.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        rl rlVar = (rl) ph5.n0.Y(this.f288828d, i16);
        String str = rlVar != null ? rlVar.f409146e : null;
        return str == null ? "" : str;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        rl rlVar = (rl) this.f288828d.get(i16);
        Context context = container.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d0 d0Var = new d0(context, null, 0, rlVar, this.f288829e, 6, null);
        container.addView(d0Var);
        this.f288830f.put(i16, d0Var);
        return d0Var;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object any) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(any, "any");
        return kotlin.jvm.internal.o.b(view, any);
    }
}
