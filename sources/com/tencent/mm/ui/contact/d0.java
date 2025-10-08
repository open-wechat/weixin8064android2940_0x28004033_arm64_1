package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f193725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f193726e;

    public d0(g0 g0Var, f0 f0Var) {
        this.f193726e = g0Var;
        this.f193725d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/AddressUIEntranceHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f193725d;
        int iOrdinal = f0Var.ordinal();
        g0 g0Var = this.f193726e;
        if (iOrdinal == 0) {
            Intent intent = new Intent();
            intent.setClassName(g0Var.f193792d, "com.tencent.mm.ui.contact.ChatroomContactUI");
            Context context = g0Var.f193792d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (iOrdinal == 1) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_label_click_source", 2);
            oq4.l.j(g0Var.f193792d, "label", ".ui.ContactLabelManagerUI", intent2, null);
        } else if (iOrdinal == 2) {
            oq4.l.j(g0Var.f193792d, "ipcall", ".ui.IPCallAddressUI", new Intent(), null);
        } else if (iOrdinal != 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactEntranceView", "[cpan] unknow type for click. type:%s", f0Var);
        } else {
            Intent intent3 = new Intent(g0Var.f193792d, (Class<?>) OnlyChatContactMgrUI.class);
            Context context2 = g0Var.f193792d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(context2, arrayList3.toArray(), "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
