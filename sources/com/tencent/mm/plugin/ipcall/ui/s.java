package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f134524d;

    public s(w wVar) {
        this.f134524d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof Integer) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            w wVar = this.f134524d;
            bz2.c item = wVar.getItem(iIntValue);
            Intent intent = new Intent(wVar.f196425e, (Class<?>) IPCallUserProfileUI.class);
            intent.putExtra("IPCallProfileUI_contactid", item.field_contactId);
            intent.putExtra("IPCallProfileUI_systemUsername", item.field_systemAddressBookUsername);
            intent.putExtra("IPCallProfileUI_wechatUsername", item.field_wechatUsername);
            Context context = wVar.f196425e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
