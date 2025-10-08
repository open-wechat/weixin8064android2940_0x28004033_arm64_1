package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ro implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ to f124957d;

    public ro(to toVar) {
        this.f124957d = toVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$createSelectView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f124957d.f125098c;
        if (v1Var != null) {
            v1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$createSelectView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
