package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f198878d;

    public j0(o0 o0Var) {
        this.f198878d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MultiPicker$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f198878d;
        n0 n0Var = o0Var.f198916o;
        o9.i iVar = o0Var.f198902a;
        if (iVar != null) {
            iVar.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MultiPicker$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
