package wk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f392797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392798e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f392799f;

    public b3(b4 b4Var, qd2.m0 m0Var, tb2.e eVar) {
        this.f392797d = b4Var;
        this.f392798e = m0Var;
        this.f392799f = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpCartBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4 b4Var = this.f392797d;
        qd2.m0 m0Var = this.f392798e;
        b4Var.O(m0Var);
        kotlinx.coroutines.x0 x0Var = b4Var.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new b1(b4Var, this.f392799f, m0Var, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpCartBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
