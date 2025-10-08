package com.tencent.mm.plugin.product.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductSubmitUI f144484d;

    public f1(MallProductSubmitUI mallProductSubmitUI) {
        this.f144484d = mallProductSubmitUI;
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
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSubmitUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MallProductSubmitUI mallProductSubmitUI = this.f144484d;
        mallProductSubmitUI.dismissDialog(1);
        mallProductSubmitUI.f144440x.t(i16);
        mallProductSubmitUI.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSubmitUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
