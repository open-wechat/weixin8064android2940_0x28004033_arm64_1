package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f198346d;

    public a3(o3 o3Var) {
        this.f198346d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f198346d;
        n3 n3Var = o3Var.K;
        if (n3Var != null) {
            n3Var.a(o3Var.f198535d, 0);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
