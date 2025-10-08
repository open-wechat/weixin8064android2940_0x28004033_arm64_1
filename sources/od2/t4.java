package od2;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class t4 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f318579d = "FinderLiveGiftViewPagerAdapter";

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f318580e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f318581f = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.view.View r6, com.tencent.mm.view.recyclerview.WxRecyclerView r7) {
        /*
            r5 = this;
            r0 = 2131315209(0x7f094a09, float:1.8248865E38)
            android.view.View r6 = r6.findViewById(r0)
            android.widget.TextView r6 = (android.widget.TextView) r6
            androidx.recyclerview.widget.c2 r0 = r7.getAdapter()
            boolean r1 = r0 instanceof od2.s4
            r2 = 0
            if (r1 == 0) goto L15
            od2.s4 r0 = (od2.s4) r0
            goto L16
        L15:
            r0 = r2
        L16:
            r1 = 0
            if (r0 == 0) goto L22
            java.util.ArrayList r3 = r0.f318538g
            java.lang.Object r3 = ph5.n0.Y(r3, r1)
            z52.h r3 = (z52.h) r3
            goto L23
        L22:
            r3 = r2
        L23:
            boolean r4 = r3 instanceof z52.h
            if (r4 == 0) goto L28
            r2 = r3
        L28:
            if (r2 == 0) goto L36
            int r2 = r2.field_flag
            r3 = 256(0x100, float:3.59E-43)
            boolean r2 = ah0.v.y(r2, r3)
            r3 = 1
            if (r2 != r3) goto L36
            goto L37
        L36:
            r3 = r1
        L37:
            if (r3 == 0) goto L52
            int r0 = r0.getItemCount()
            r2 = 4
            if (r0 > r2) goto L52
            r6.setVisibility(r1)
            android.content.Context r7 = r7.getContext()
            r0 = 2131765520(0x7f102910, float:1.9162204E38)
            java.lang.String r7 = r7.getString(r0)
            r6.setText(r7)
            goto L57
        L52:
            r7 = 8
            r6.setVisibility(r7)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.t4.a(android.view.View, com.tencent.mm.view.recyclerview.WxRecyclerView):void");
    }

    public final void b() {
        Iterator it = this.f318580e.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) it.next()).getAdapter();
            s4 s4Var = adapter instanceof s4 ? (s4) adapter : null;
            if (s4Var != null) {
                s4Var.w("", 0);
            }
        }
    }

    public final void c(String curGiftId, int i16) {
        kotlin.jvm.internal.o.g(curGiftId, "curGiftId");
        Iterator it = this.f318580e.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) it.next()).getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.adapter.FinderLiveGiftGridAdapter");
            ((s4) adapter).w(curGiftId, i16);
        }
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(object, "object");
        com.tencent.mm.sdk.platformtools.m2.j(this.f318579d, "destroyItem pos:" + i16, null);
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f318580e.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object object) {
        kotlin.jvm.internal.o.g(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        com.tencent.mm.sdk.platformtools.m2.j(this.f318579d, "instantiateItem pos:" + i16, null);
        Object obj = this.f318581f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ViewGroup viewGroup = (ViewGroup) obj;
        container.addView(viewGroup, new ViewPager.LayoutParams());
        return viewGroup;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View p06, Object p16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        return kotlin.jvm.internal.o.b(p06, p16);
    }
}
