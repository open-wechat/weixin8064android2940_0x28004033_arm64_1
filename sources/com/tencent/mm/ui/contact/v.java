package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.ui.contact.AddressUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class v implements View.OnClickListener {
    public v(AddressUI.AddressUIFragment addressUIFragment) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
