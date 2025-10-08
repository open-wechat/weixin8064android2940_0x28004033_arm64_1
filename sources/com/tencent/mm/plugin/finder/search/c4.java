package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import wq4.tl2;
import wq4.ul2;

/* loaded from: classes2.dex */
public final class c4 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f118209d;

    public c4(di5.l lVar) {
        this.f118209d = lVar;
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
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        h4 h4Var = h4.f118275a;
        tl2 tl2Var = h4.f118276b;
        String string = ((ul2) tl2Var.getList(0).get(i16)).getString(1);
        if (string == null) {
            string = "";
        }
        this.f118209d.invoke(string);
        String string2 = ((ul2) tl2Var.getList(0).get(i16)).getString(1);
        h4Var.b(string2 != null ? string2 : "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
