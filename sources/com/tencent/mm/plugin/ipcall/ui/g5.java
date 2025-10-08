package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes3.dex */
public class g5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134364d;

    public g5(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134364d = iPCallShareCouponUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_IPCALL_RECHARGE_SHOW_REDDOT_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) r2VarQ.m(y2Var, bool)).booleanValue()) {
            zy2.h.a(3, -1, -1);
        }
        n8.b().q().x(y2Var, bool);
        IPCallShareCouponUI iPCallShareCouponUI = this.f134364d;
        iPCallShareCouponUI.f134219g.setVisibility(8);
        Intent intent = new Intent();
        intent.setClass(iPCallShareCouponUI.getContext(), IPCallRechargeUI.class);
        IPCallShareCouponUI iPCallShareCouponUI2 = this.f134364d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(iPCallShareCouponUI2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        iPCallShareCouponUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(iPCallShareCouponUI2, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
