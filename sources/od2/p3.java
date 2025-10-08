package od2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p3 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f318458d = "FinderLiveFansPagerAdapter";

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f318459e = new ArrayList();

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(object, "object");
        com.tencent.mm.sdk.platformtools.m2.j(this.f318458d, "destroyItem pos:" + i16, null);
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f318459e.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        com.tencent.mm.sdk.platformtools.m2.j(this.f318458d, "instantiateItem pos:" + i16, null);
        Object obj = this.f318459e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        View view = (View) obj;
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View p06, Object p16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        return kotlin.jvm.internal.o.b(p06, p16);
    }
}
