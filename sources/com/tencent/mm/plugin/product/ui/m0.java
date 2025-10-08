package com.tencent.mm.plugin.product.ui;

import android.util.Pair;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class m0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallProductSelectSkuUI f144511d;

    public m0(MallProductSelectSkuUI mallProductSelectSkuUI) {
        this.f144511d = mallProductSelectSkuUI;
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
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSelectSkuUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Pair pair = (Pair) view.getTag();
        MallProductSelectSkuUI mallProductSelectSkuUI = this.f144511d;
        nf3.j jVar = mallProductSelectSkuUI.f144421q;
        String str = (String) pair.first;
        String str2 = (String) pair.second;
        Map map = jVar.f310912o;
        HashMap map2 = (HashMap) map;
        if (!map2.containsKey(str) || !((String) map2.get(str)).equals(str2)) {
            map2.put(str, str2);
            String strM = nf3.j.m(map);
            jVar.f310904g = strM;
            Map map3 = jVar.f310911n;
            if (map3 != null) {
                jVar.f310915r = (nf3.l) ((HashMap) map3).get(strM);
            }
            mallProductSelectSkuUI.f144423s = lVar;
            mallProductSelectSkuUI.K6();
            ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSelectSkuUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
        map2.remove(str);
        String strM2 = nf3.j.m(map);
        jVar.f310904g = strM2;
        Map map4 = jVar.f310911n;
        jVar.f310915r = map4 != null ? (nf3.l) ((HashMap) map4).get(strM2) : null;
        jVar.v();
        lVar = jVar.f310915r;
        mallProductSelectSkuUI.f144423s = lVar;
        mallProductSelectSkuUI.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSelectSkuUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
