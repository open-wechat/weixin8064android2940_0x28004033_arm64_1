package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class g0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f134356d;

    public g0(m0 m0Var) {
        this.f134356d = m0Var;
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
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        m0 m0Var = this.f134356d;
        if (m0Var.f134455b.p(i16)) {
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (adapterView instanceof ListView) {
            bz2.l lVar = (bz2.l) m0Var.f134455b.f134405q.get(i16 - ((ListView) adapterView).getHeaderViewsCount());
            if (lVar == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            bz2.c cVarR0 = lVar.field_addressId > 0 ? com.tencent.mm.plugin.ipcall.model.r.aa().R0(lVar.field_addressId) : null;
            Intent intent = new Intent(m0Var.f134457d, (Class<?>) IPCallUserProfileUI.class);
            if (cVarR0 != null) {
                intent.putExtra("IPCallProfileUI_contactid", cVarR0.field_contactId);
                intent.putExtra("IPCallProfileUI_systemUsername", cVarR0.field_systemAddressBookUsername);
                intent.putExtra("IPCallProfileUI_wechatUsername", cVarR0.field_wechatUsername);
            } else {
                intent.putExtra("IPCallProfileUI_phonenumber", lVar.field_phonenumber);
            }
            intent.putExtra("IPCallProfileUI_isNeedShowRecord", true);
            IPCallAddressUI iPCallAddressUI = m0Var.f134457d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(iPCallAddressUI, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$4", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iPCallAddressUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(iPCallAddressUI, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$4", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
