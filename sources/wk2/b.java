package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.pr0;
import wq4.rm;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f392786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pr0 f392787e;

    public b(p pVar, pr0 pr0Var) {
        this.f392786d = pVar;
        this.f392787e = pr0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bind$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f392786d;
        tb2.e eVar = pVar.f393013e;
        pr0 pr0Var = this.f392787e;
        p.j(pVar, pr0Var, eVar);
        rm rmVar = (rm) pr0Var.getCustom(8);
        if (rmVar == null || (string = rmVar.getString(2)) == null) {
            string = "";
        }
        pVar.q(pr0Var, 0L, string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bind$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
