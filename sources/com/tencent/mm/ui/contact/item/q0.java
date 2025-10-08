package com.tencent.mm.ui.contact.item;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f193998d;

    public q0(u0 u0Var) {
        this.f193998d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/item/HeaderViewDataItem$HeaderViewItem$fillingViewItem$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f193998d.B;
        if (e1Var != null) {
            e1Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/item/HeaderViewDataItem$HeaderViewItem$fillingViewItem$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
