package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f93990d;

    public k(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f93990d = exdeviceAddDataSourceUI;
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
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        int headerViewsCount = i16 - ((ListView) adapterView).getHeaderViewsCount();
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f93990d;
        u uVar = (u) ((LinkedList) exdeviceAddDataSourceUI.f93621f.f94117d).get(headerViewsCount);
        if (uVar.f94140e != v.NORMAL) {
            ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (!exdeviceAddDataSourceUI.L6(uVar.f94137b, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "try connect device failed.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            exdeviceAddDataSourceUI.runOnUiThread(new c(exdeviceAddDataSourceUI, uVar.f94137b));
            uVar.f94140e = v.ADDING;
            exdeviceAddDataSourceUI.f93621f.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
