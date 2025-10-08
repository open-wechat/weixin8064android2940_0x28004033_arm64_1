package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f198876d;

    public i0(o0 o0Var) {
        this.f198876d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MultiPicker$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f198876d;
        ArrayList arrayListA = o0Var.f198915n.a();
        n0 n0Var = o0Var.f198916o;
        if (n0Var != null) {
            n0Var.a(true, arrayListA);
        }
        o9.i iVar = o0Var.f198902a;
        if (iVar != null) {
            iVar.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MultiPicker$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
