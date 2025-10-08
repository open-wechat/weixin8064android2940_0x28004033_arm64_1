package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f6 implements View.OnClickListener {
    public f6(l6 l6Var) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/TalkUIController$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.ipcall.model.r.fa().f134038i.d();
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/TalkUIController$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
