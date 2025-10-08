package oi2;

import android.view.View;
import android.widget.AdapterView;
import di5.l;
import java.util.ArrayList;
import wq4.tl2;
import wq4.ul2;

/* loaded from: classes10.dex */
public final class b implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f319960d;

    public b(l lVar) {
        this.f319960d = lVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        g gVar = g.f319966a;
        tl2 tl2Var = g.f319967b;
        String string = ((ul2) tl2Var.getList(0).get(i16)).getString(1);
        if (string == null) {
            string = "";
        }
        this.f319960d.invoke(string);
        String string2 = ((ul2) tl2Var.getList(0).get(i16)).getString(1);
        gVar.b(string2 != null ? string2 : "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
