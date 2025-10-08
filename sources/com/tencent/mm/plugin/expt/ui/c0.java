package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KvInfoUI f94290d;

    public c0(KvInfoUI kvInfoUI) {
        this.f94290d = kvInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/KvInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = ny1.b.aa().f315312f;
        if (map != null && map.size() > 0) {
            ArrayList arrayList2 = new ArrayList(map.keySet());
            com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(this.f94290d.getContext(), arrayList2);
            b0Var.i(0);
            b0Var.f198850t = new b0(this, b0Var, arrayList2);
            b0Var.l();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/KvInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
