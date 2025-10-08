package wk2;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f393141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f393142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f393143f;

    public y(i0 i0Var, List list, String str) {
        this.f393141d = i0Var;
        this.f393142e = list;
        this.f393143f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveCouponListEntranceViewHolder$setupCouponItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f393141d;
        i0Var.f392912a.J(true);
        if (md2.k4.f304092a.A1()) {
            i0.a(i0Var, 14);
        } else {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.u3 u3Var = yc2.u3.f434624u;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : this.f393142e) {
                if (((sf2.j5) obj) instanceof qd2.k0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                sf2.j5 j5Var = (sf2.j5) it.next();
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowCouponItem");
                arrayList3.add((qd2.k0) j5Var);
            }
            p0Var.gc(u3Var, arrayList3, this.f393143f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveCouponListEntranceViewHolder$setupCouponItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
