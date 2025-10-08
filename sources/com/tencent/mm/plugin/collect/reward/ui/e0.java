package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ QrRewardSelectMoneyUI f90879d;

    public e0(QrRewardSelectMoneyUI qrRewardSelectMoneyUI) {
        this.f90879d = qrRewardSelectMoneyUI;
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
        ie0.a.b("com/tencent/mm/plugin/collect/reward/ui/QrRewardSelectMoneyUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        QrRewardSelectMoneyUI.L6(this.f90879d, ((Integer) adapterView.getAdapter().getItem(i16)).intValue(), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/collect/reward/ui/QrRewardSelectMoneyUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
