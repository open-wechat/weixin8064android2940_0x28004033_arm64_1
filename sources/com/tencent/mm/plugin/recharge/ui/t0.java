package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class t0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146007d;

    public t0(RechargeUI rechargeUI) {
        this.f146007d = rechargeUI;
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
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$14", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RechargeUI rechargeUI = this.f146007d;
        rechargeUI.dismissDialog(1);
        rechargeUI.f145920w = (MallRechargeProduct) rechargeUI.f145914q.f145968d.get(i16);
        rechargeUI.f145914q.a(i16);
        rechargeUI.f145914q.notifyDataSetChanged();
        Map map = rechargeUI.B;
        MallRechargeProduct mallRechargeProduct = rechargeUI.f145920w;
        ((HashMap) map).remove(rechargeUI.M6(mallRechargeProduct.f145865r, mallRechargeProduct.f145856f, rechargeUI.N6()));
        rechargeUI.K6();
        rechargeUI.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$14", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
