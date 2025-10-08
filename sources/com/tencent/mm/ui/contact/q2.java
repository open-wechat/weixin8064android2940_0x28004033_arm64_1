package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194188d;

    public q2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194188d = contactRemarkInfoModUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkInfoModUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactRemarkInfoModUI.N1;
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194188d;
        contactRemarkInfoModUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) contactRemarkInfoModUI.getContext(), 1, true);
        i1Var.f198461i = new c2(contactRemarkInfoModUI);
        i1Var.f198469q = new d2(contactRemarkInfoModUI);
        i1Var.u();
        contactRemarkInfoModUI.Q6();
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
