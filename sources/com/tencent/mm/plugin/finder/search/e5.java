package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import wq4.tl2;
import wq4.ul2;

/* loaded from: classes2.dex */
public final class e5 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ l5 f118237d;

    public e5(l5 l5Var) {
        this.f118237d = l5Var;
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
        ie0.a.b("com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        di5.p pVar = this.f118237d.f118328b;
        Integer numValueOf = Integer.valueOf(i16);
        j5 j5Var = j5.f118298a;
        tl2 tl2Var = j5.f118299b;
        String string = ((ul2) tl2Var.getList(0).get(i16)).getString(1);
        if (string == null) {
            string = "";
        }
        pVar.invoke(numValueOf, string);
        String string2 = ((ul2) tl2Var.getList(0).get(i16)).getString(1);
        j5Var.b(string2 != null ? string2 : "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
