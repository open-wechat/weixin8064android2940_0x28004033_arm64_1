package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class v0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavCleanUI f95809d;

    public v0(FavCleanUI favCleanUI) {
        this.f95809d = favCleanUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavCleanUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95809d.f94768f;
        if (cVar != null) {
            cVar.onItemClick(adapterView, view, i16, j16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavCleanUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
