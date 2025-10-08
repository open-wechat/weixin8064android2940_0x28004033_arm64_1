package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146039d;

    public z0(RechargeUI rechargeUI) {
        this.f146039d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RechargeUI.H;
        RechargeUI rechargeUI = this.f146039d;
        if (rechargeUI.K6()) {
            if (rechargeUI.f145915r.getInputRecord().f270052d == 0) {
                tw4.e1.z(rechargeUI, rechargeUI.getString(R.string.gsn, rechargeUI.f145915r.getText().toString()), "", rechargeUI.getString(R.string.f46580zu), rechargeUI.getString(R.string.f46474wx), new p0(rechargeUI), null);
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                MallRechargeProduct mallRechargeProduct = rechargeUI.f145920w;
                rechargeUI.L6(new ih3.h(mallRechargeProduct.f145855e, mallRechargeProduct.f145854d, mallRechargeProduct.f145856f, rechargeUI.O6()));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
