package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class w2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f198646d;

    public w2(o3 o3Var) {
        this.f198646d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = this.f198646d.E;
        if (l3Var != null) {
            l3Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
