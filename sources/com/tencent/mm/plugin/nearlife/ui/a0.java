package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectPoiCategoryUI f143488d;

    public a0(SelectPoiCategoryUI selectPoiCategoryUI) {
        this.f143488d = selectPoiCategoryUI;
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
        ie0.a.b("com/tencent/mm/plugin/nearlife/ui/SelectPoiCategoryUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SelectPoiCategoryUI selectPoiCategoryUI = this.f143488d;
        ((ArrayList) selectPoiCategoryUI.f143470h).size();
        Intent intent = new Intent();
        intent.putExtra("poi_category", (String) ((ArrayList) selectPoiCategoryUI.f143470h).get(i16));
        selectPoiCategoryUI.setResult(-1, intent);
        selectPoiCategoryUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/SelectPoiCategoryUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
