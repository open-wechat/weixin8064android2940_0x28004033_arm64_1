package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.f15;

/* loaded from: classes3.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f392899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f392900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tw4.d5 f392901g;

    public h3(qd2.m0 m0Var, b4 b4Var, tb2.e eVar, tw4.d5 d5Var) {
        this.f392898d = m0Var;
        this.f392899e = b4Var;
        this.f392900f = eVar;
        this.f392901g = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.m0 m0Var = this.f392898d;
        f15 f15Var = (f15) m0Var.f335606v.getCustom(76);
        boolean z16 = false;
        if (f15Var != null && f15Var.getBoolean(1)) {
            z16 = true;
        }
        b4 b4Var = this.f392899e;
        b4.p(b4Var, "\u62c7\u6307\u8d5e", m0Var, true, z16);
        b4.l(b4Var, this.f392900f, m0Var, z16);
        this.f392901g.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
