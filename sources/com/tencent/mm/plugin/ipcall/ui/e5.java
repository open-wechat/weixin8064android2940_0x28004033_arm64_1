package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes3.dex */
public class e5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134324d;

    public e5(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134324d = iPCallShareCouponUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_IPCALL_MSG_CENTER_SHOW_REDDOT_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) r2VarQ.m(y2Var, bool)).booleanValue()) {
            zy2.h.a(4, -1, ((Integer) n8.b().q().m(com.tencent.mm.storage.y2.USERFINO_IPCALL_MSG_CENTER_SHOW_REDDOT_TYPE_INT, -1)).intValue());
        }
        n8.b().q().x(com.tencent.mm.storage.y2.USERFINO_IPCALL_MSG_CENTER_SHOW_REDDOT_TYPE_INT, -1);
        n8.b().q().x(y2Var, bool);
        IPCallShareCouponUI iPCallShareCouponUI = this.f134324d;
        iPCallShareCouponUI.f134226q.setVisibility(8);
        Intent intent = new Intent();
        intent.setClass(iPCallShareCouponUI.getContext(), IPCallMsgUI.class);
        AppCompatActivity context = iPCallShareCouponUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
