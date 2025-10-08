package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194265d;

    public v2(ContactRemarkInfoModUI contactRemarkInfoModUI, g2 g2Var) {
        this.f194265d = contactRemarkInfoModUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkInfoModUI$LabelEditOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactRemarkInfoModUI.N1;
        this.f194265d.V6(false);
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$LabelEditOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
