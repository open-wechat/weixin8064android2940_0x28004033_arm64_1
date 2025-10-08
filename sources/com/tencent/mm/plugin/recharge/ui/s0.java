package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes13.dex */
public class s0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146005d;

    public s0(RechargeUI rechargeUI) {
        this.f146005d = rechargeUI;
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
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$13", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RechargeUI rechargeUI = this.f146005d;
        rechargeUI.dismissDialog(1);
        Objects.toString(rechargeUI.f145920w);
        rechargeUI.f145920w = (MallRechargeProduct) rechargeUI.f145913p.f145968d.get(i16);
        rechargeUI.f145913p.a(i16);
        rechargeUI.f145913p.notifyDataSetChanged();
        Objects.toString(rechargeUI.f145920w);
        rechargeUI.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$13", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
