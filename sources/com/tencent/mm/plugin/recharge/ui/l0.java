package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f145984d;

    public l0(PhoneRechargeUI phoneRechargeUI) {
        this.f145984d = phoneRechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strValueOf;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PhoneRechargeUI phoneRechargeUI = this.f145984d;
        me4.a1 a1Var = phoneRechargeUI.L;
        if (a1Var == null) {
            m2.e("MicroMsg.PhoneRechargeUI", "hy: no banner but show ad. should not happen", null);
        } else if (a1Var != null) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_PHONE_RECHARGE_CLOSED_BANNER_STRING;
            String str = (String) r2VarD.m(y2Var, "");
            if (x8.K0(str)) {
                strValueOf = String.valueOf(phoneRechargeUI.L.f304471d);
            } else {
                strValueOf = str + ";" + phoneRechargeUI.L.f304471d;
            }
            j1.u().d().x(y2Var, strValueOf);
            j1.u().d().i(true);
        }
        View view2 = phoneRechargeUI.f145885e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
