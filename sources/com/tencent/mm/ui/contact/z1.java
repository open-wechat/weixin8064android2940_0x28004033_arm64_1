package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class z1 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194317d;

    public z1(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194317d = contactRemarkInfoModUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkInfoModUI$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(this.f194317d.getContext(), view);
        rVar.f316747u = new x1(this);
        rVar.f316750x = new y1(this);
        rVar.m();
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
