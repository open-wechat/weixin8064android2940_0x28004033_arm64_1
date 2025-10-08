package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f198928d;

    public t(b0 b0Var) {
        this.f198928d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MMOptionPicker$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f198928d;
        CustomOptionPickNew customOptionPickNew = b0Var.f198847q;
        String strA = customOptionPickNew == null ? null : customOptionPickNew.a();
        CustomOptionPickNew customOptionPickNew2 = b0Var.f198848r;
        String strA2 = customOptionPickNew2 == null ? null : customOptionPickNew2.a();
        z zVar = b0Var.f198850t;
        if (zVar != null) {
            zVar.onResult(true, strA, strA2);
        }
        CustomOptionPickNew customOptionPickNew3 = b0Var.f198847q;
        String strA3 = customOptionPickNew3 == null ? null : customOptionPickNew3.a();
        CustomOptionPickNew customOptionPickNew4 = b0Var.f198848r;
        String strA4 = customOptionPickNew4 == null ? null : customOptionPickNew4.a();
        CustomOptionPickNew customOptionPickNew5 = b0Var.f198849s;
        String strA5 = customOptionPickNew5 != null ? customOptionPickNew5.a() : null;
        y yVar = b0Var.f198851u;
        if (yVar != null) {
            yVar.a(true, strA3, strA4, strA5);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MMOptionPicker$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
