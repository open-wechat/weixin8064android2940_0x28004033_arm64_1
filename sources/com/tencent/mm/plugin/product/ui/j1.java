package com.tencent.mm.plugin.product.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class j1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductUI f144504d;

    public j1(MallProductUI mallProductUI) {
        this.f144504d = mallProductUI;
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
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        i iVar = (i) view.getTag();
        int i17 = iVar.f144498f;
        MallProductUI mallProductUI = this.f144504d;
        if (i17 == 2) {
            nf3.t tVar = mallProductUI.f144457w.f310899b;
            LinkedList linkedList = tVar.f310949e.f319318i;
            if (linkedList != null && linkedList.size() > 0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = tVar.f310949e.f319318i.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) it.next());
                }
                iVar.f144499g = arrayList2;
            }
        }
        mallProductUI.f144453s.a(mallProductUI, view, i16);
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
