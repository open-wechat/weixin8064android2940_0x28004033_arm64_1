package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ eg f113053d;

    public rf(eg egVar) {
        this.f113053d = egVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget$initHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        eg egVar = this.f113053d;
        egVar.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(egVar.getContext(), 1, false);
        i1Var.f198461i = new xf(0, egVar, 1);
        i1Var.e(false);
        i1Var.f198469q = new yf(egVar, 0, 1);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget$initHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
