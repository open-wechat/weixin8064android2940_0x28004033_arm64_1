package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class c implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallEditText f145928d;

    public c(MallEditText mallEditText) {
        this.f145928d = mallEditText;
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
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/MallEditText$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MallEditText mallEditText = this.f145928d;
        mallEditText.f145881u = mallEditText.f145873m.getItem(i16);
        ih3.a aVar = mallEditText.f145881u;
        if (aVar != null) {
            String str = aVar.f270049a;
            String str2 = aVar.f270050b;
            mallEditText.setInput(aVar);
        }
        mallEditText.f145870g.dismissDropDown();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/MallEditText$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
