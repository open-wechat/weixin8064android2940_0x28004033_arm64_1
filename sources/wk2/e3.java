package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.d15;

/* loaded from: classes3.dex */
public final class e3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f392870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f392871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tw4.d5 f392872g;

    public e3(qd2.m0 m0Var, b4 b4Var, tb2.e eVar, tw4.d5 d5Var) {
        this.f392869d = m0Var;
        this.f392870e = b4Var;
        this.f392871f = eVar;
        this.f392872g = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.m0 m0Var = this.f392869d;
        d15 d15Var = (d15) m0Var.f335606v.getCustom(75);
        boolean z16 = false;
        if (d15Var != null && d15Var.getBoolean(1)) {
            z16 = true;
        }
        b4 b4Var = this.f392870e;
        b4.p(b4Var, "\u6536\u85cf", m0Var, true, z16);
        b4.k(b4Var, this.f392871f, m0Var, z16);
        this.f392872g.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
