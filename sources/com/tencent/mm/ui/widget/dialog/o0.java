package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198529d;

    public o0(i1 i1Var) {
        this.f198529d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f198529d;
        i1Var.t();
        x0 x0Var = i1Var.A;
        if (x0Var != null) {
            x0Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
