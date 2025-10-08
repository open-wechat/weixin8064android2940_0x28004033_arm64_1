package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallCountryCodeSelectUI f134496d;

    public o1(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI) {
        this.f134496d = iPCallCountryCodeSelectUI;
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
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallCountryCodeSelectUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Intent intent = new Intent();
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI = this.f134496d;
        if (i16 >= iPCallCountryCodeSelectUI.f134108e.getHeaderViewsCount()) {
            a aVar = (a) iPCallCountryCodeSelectUI.f134109f.getItem(i16 - iPCallCountryCodeSelectUI.f134108e.getHeaderViewsCount());
            intent.putExtra("country_name", aVar.f134266a);
            intent.putExtra("couttry_code", aVar.f134267b);
            iPCallCountryCodeSelectUI.setResult(100, intent);
        }
        iPCallCountryCodeSelectUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallCountryCodeSelectUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
