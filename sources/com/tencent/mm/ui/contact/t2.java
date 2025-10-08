package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class t2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194240d;

    public t2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194240d = contactRemarkInfoModUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkInfoModUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContactRemarkInfoModUI.L6(this.f194240d, 1);
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
