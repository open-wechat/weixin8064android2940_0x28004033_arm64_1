package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class f3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f198399d;

    public f3(o3 o3Var) {
        this.f198399d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = this.f198399d.E;
        if (l3Var != null) {
            l3Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
