package com.tencent.mm.plugin.product.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class z0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductSubmitUI f144575d;

    public z0(MallProductSubmitUI mallProductSubmitUI) {
        this.f144575d = mallProductSubmitUI;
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
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSubmitUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        i iVar = (i) view.getTag();
        int i17 = iVar.f144498f;
        MallProductSubmitUI mallProductSubmitUI = this.f144575d;
        if (i17 == 1) {
            Object obj = iVar.f144499g;
            if (obj instanceof String) {
                mallProductSubmitUI.f144440x.f310909l = (String) obj;
            }
        } else if (i17 == 2) {
            nf3.t tVar = mallProductSubmitUI.f144440x.f310899b;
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
        mallProductSubmitUI.f144438v.a(mallProductSubmitUI, view, i16);
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSubmitUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
