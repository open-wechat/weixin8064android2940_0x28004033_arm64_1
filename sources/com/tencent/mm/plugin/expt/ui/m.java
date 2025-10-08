package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptDebugUI f94305d;

    public m(ExptDebugUI exptDebugUI) {
        this.f94305d = exptDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptDebugUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayListGa = oy1.e.Hb().ga();
        if (arrayListGa != null && arrayListGa.size() > 0) {
            int size = arrayListGa.size();
            String[] strArr = new String[size];
            for (int i16 = 0; i16 < size; i16++) {
                strArr[i16] = arrayListGa.get(i16) + "";
            }
            com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(this.f94305d.getContext(), strArr);
            b0Var.i(0);
            b0Var.f198850t = new l(this, b0Var, strArr);
            b0Var.l();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptDebugUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
