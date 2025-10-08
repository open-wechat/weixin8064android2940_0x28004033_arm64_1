package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class eo implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ so f111709d;

    public eo(so soVar) {
        this.f111709d = soVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostCoverWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        so soVar = this.f111709d;
        soVar.getClass();
        if (rg0.j1.u().l()) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(soVar.B3(), 1, false);
            i1Var.f198461i = new ho(soVar);
            i1Var.f198469q = new io(soVar);
            i1Var.A = new jo(soVar);
            i1Var.u();
        } else {
            tw4.u7.l(soVar.B3());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostCoverWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
