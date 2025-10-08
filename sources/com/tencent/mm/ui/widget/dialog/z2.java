package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f198665d;

    public z2(o3 o3Var) {
        this.f198665d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f198665d;
        n3 n3Var = o3Var.K;
        if (n3Var != null) {
            n3Var.a(o3Var.f198535d, 1);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
