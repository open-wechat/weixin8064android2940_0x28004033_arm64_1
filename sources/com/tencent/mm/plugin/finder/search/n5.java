package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class n5 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ t5 f118354d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f118355e;

    public n5(t5 t5Var, di5.p pVar) {
        this.f118354d = t5Var;
        this.f118355e = pVar;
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
        ie0.a.b("com/tencent/mm/plugin/finder/search/RingtoneSearchSuggestionManager$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        t5 t5Var = this.f118354d;
        t5Var.f118449m = t5Var.f118447h.getItem(i16).toString();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "onItemClick : " + i16 + " query:" + t5Var.f118449m, null);
        this.f118355e.invoke(Integer.valueOf(i16), t5Var.f118449m);
        if (kotlin.jvm.internal.o.b(t5Var.f118449m, t5Var.f118444e.getEditText().getText().toString())) {
            t5Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/RingtoneSearchSuggestionManager$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
