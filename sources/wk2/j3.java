package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.f15;

/* loaded from: classes3.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f392938d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f392939e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392940f;

    public j3(b4 b4Var, tb2.e eVar, qd2.m0 m0Var) {
        this.f392938d = b4Var;
        this.f392939e = eVar;
        this.f392940f = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.m0 m0Var = this.f392940f;
        f15 f15Var = (f15) m0Var.f335606v.getCustom(76);
        boolean z16 = false;
        if (f15Var != null && f15Var.getBoolean(1)) {
            z16 = true;
        }
        b4.l(this.f392938d, this.f392939e, m0Var, z16);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpFavBtn$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
