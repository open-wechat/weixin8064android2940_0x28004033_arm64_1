package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f134361d;

    public g3(j3 j3Var) {
        this.f134361d = j3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        bz2.c cVarR0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof Integer) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            j3 j3Var = this.f134361d;
            if (!cz2.f.c(j3Var.f196425e)) {
                ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            bz2.l lVar = (bz2.l) j3Var.f134405q.get(iIntValue);
            long j16 = lVar.field_addressId;
            if (j16 > 0) {
                HashMap map = j3Var.f134404p;
                cVarR0 = map.containsKey(Long.valueOf(j16)) ? (bz2.c) map.get(Long.valueOf(lVar.field_addressId)) : com.tencent.mm.plugin.ipcall.model.r.aa().R0(lVar.field_addressId);
                if (cVarR0 != null) {
                    map.put(Long.valueOf(lVar.field_addressId), cVarR0);
                }
            } else {
                cVarR0 = null;
            }
            if (cVarR0 != null) {
                Intent intent = new Intent(j3Var.f196425e, (Class<?>) IPCallTalkUI.class);
                intent.putExtra("IPCallTalkUI_phoneNumber", lVar.field_phonenumber);
                intent.putExtra("IPCallTalkUI_contactId", cVarR0.field_contactId);
                intent.putExtra("IPCallTalkUI_nickname", cVarR0.field_systemAddressBookUsername);
                intent.putExtra("IPCallTalkUI_toWechatUsername", cVarR0.field_wechatUsername);
                intent.putExtra("IPCallTalkUI_dialScene", 3);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12059, 0, 0, 0, 0, 3);
                ((FragmentActivity) j3Var.f196425e).startActivityForResult(intent, 1001);
            } else {
                Intent intent2 = new Intent(j3Var.f196425e, (Class<?>) IPCallTalkUI.class);
                intent2.putExtra("IPCallTalkUI_phoneNumber", lVar.field_phonenumber);
                intent2.putExtra("IPCallTalkUI_dialScene", 3);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12059, 0, 0, 0, 0, 3);
                ((FragmentActivity) j3Var.f196425e).startActivityForResult(intent2, 1001);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
