package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CountryCodeUI f197075d;

    public d1(CountryCodeUI countryCodeUI) {
        this.f197075d = countryCodeUI;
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
        ie0.a.b("com/tencent/mm/ui/tools/CountryCodeUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Intent intent = new Intent();
        CountryCodeUI countryCodeUI = this.f197075d;
        if (i16 >= countryCodeUI.f196763e.getHeaderViewsCount()) {
            cv0.a aVar = (cv0.a) countryCodeUI.f196764f.getItem(i16 - countryCodeUI.f196763e.getHeaderViewsCount());
            intent.putExtra("country_name", aVar.f206380c);
            intent.putExtra("couttry_code", aVar.f206379b);
            intent.putExtra("iso_code", aVar.f206378a);
            countryCodeUI.setResult(100, intent);
        }
        countryCodeUI.finish();
        ie0.a.h(this, "com/tencent/mm/ui/tools/CountryCodeUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
