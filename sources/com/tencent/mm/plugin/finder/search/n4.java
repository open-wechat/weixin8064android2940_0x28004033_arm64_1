package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class n4 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ t4 f118352d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f118353e;

    public n4(t4 t4Var, di5.l lVar) {
        this.f118352d = t4Var;
        this.f118353e = lVar;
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
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderSearchSuggestionManager$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        t4 t4Var = this.f118352d;
        t4Var.f118440l = t4Var.f118437i.getItem(i16).toString();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "onItemClick : " + i16 + " query:" + t4Var.f118440l, null);
        t4Var.c(t4Var.f118432d, 2);
        this.f118353e.invoke(t4Var.f118440l);
        if (kotlin.jvm.internal.o.b(t4Var.f118440l, t4Var.f118430b.getEditText().getText().toString())) {
            t4Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderSearchSuggestionManager$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
