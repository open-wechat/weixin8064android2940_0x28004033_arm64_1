package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes3.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f134302d;

    public d0(m0 m0Var) {
        this.f134302d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_SHOW_REDDOT_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) r2VarQ.m(y2Var, bool)).booleanValue();
        if (zBooleanValue) {
            com.tencent.mm.storage.r2 r2VarQ2 = n8.b().q();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_SHOW_REDDOT_TYPE_INT;
            int iIntValue = ((Integer) r2VarQ2.m(y2Var2, -1)).intValue();
            zy2.h.a(2, iIntValue, -1);
            n8.b().q().x(y2Var2, -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAddressController", "set red dot type from %d to -1", Integer.valueOf(iIntValue));
        }
        String str = zBooleanValue ? "true" : "false";
        com.tencent.mm.storage.r2 r2VarQ3 = n8.b().q();
        com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_STRING;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAddressController", "set show red dot from %s to false, set account string from %s to null", str, (String) r2VarQ3.m(y2Var3, ""));
        n8.b().q().x(y2Var, bool);
        n8.b().q().x(y2Var3, "");
        if (((Integer) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_CLEAR_TYPE_INT, 0)).intValue() != 1) {
            com.tencent.mm.storage.r2 r2VarQ4 = n8.b().q();
            com.tencent.mm.storage.y2 y2Var4 = com.tencent.mm.storage.y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_STRING;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAddressController", "set account activity string from %s to null", (String) r2VarQ4.m(y2Var4, ""));
            n8.b().q().x(y2Var4, "");
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12061, 0, 0, 1, 0, 0, 0);
        m0 m0Var = this.f134302d;
        m0Var.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new i0(m0Var));
        Intent intent = new Intent();
        intent.setClass(m0Var.f134457d, IPCallShareCouponUI.class);
        IPCallAddressUI iPCallAddressUI = m0Var.f134457d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(iPCallAddressUI, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        iPCallAddressUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(iPCallAddressUI, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
