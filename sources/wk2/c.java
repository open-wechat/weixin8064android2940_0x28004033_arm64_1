package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.pr0;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f392827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pr0 f392828e;

    public c(p pVar, pr0 pr0Var) {
        this.f392827d = pVar;
        this.f392828e = pr0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bind$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f392827d;
        tb2.e eVar = pVar.f393013e;
        pr0 pr0Var = this.f392828e;
        p.j(pVar, pr0Var, eVar);
        pVar.q(pr0Var, 0L, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bind$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
