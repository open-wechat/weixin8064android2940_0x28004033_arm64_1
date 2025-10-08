package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes7.dex */
public class f implements View.OnClickListener {
    public f(ExptAppDebugUI exptAppDebugUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hw1.a.a().getClass();
        j1.d().g(new hw1.c());
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
