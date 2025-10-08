package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f198929d;

    public u(b0 b0Var) {
        this.f198929d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MMOptionPicker$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f198929d;
        z zVar = b0Var.f198850t;
        if (zVar != null) {
            zVar.onResult(false, null, null);
        }
        y yVar = b0Var.f198851u;
        if (yVar != null) {
            yVar.a(false, null, null, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MMOptionPicker$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
