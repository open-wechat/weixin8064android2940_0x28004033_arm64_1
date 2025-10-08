package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class t1 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194239d;

    public t1(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194239d = contactRemarkInfoModUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkInfoModUI$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(this.f194239d.getContext(), view);
        rVar.f316747u = new r1(this);
        rVar.f316750x = new s1(this);
        rVar.m();
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
