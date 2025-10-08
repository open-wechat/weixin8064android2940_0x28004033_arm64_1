package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.d15;

/* loaded from: classes3.dex */
public final class g3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f392888d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f392889e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392890f;

    public g3(b4 b4Var, tb2.e eVar, qd2.m0 m0Var) {
        this.f392888d = b4Var;
        this.f392889e = eVar;
        this.f392890f = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.m0 m0Var = this.f392890f;
        d15 d15Var = (d15) m0Var.f335606v.getCustom(75);
        boolean z16 = false;
        if (d15Var != null && d15Var.getBoolean(1)) {
            z16 = true;
        }
        b4.k(this.f392888d, this.f392889e, m0Var, z16);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
