package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hy implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qy f112020d;

    public hy(qy qyVar) {
        this.f112020d = qyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initMoreBtn$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f112020d.U;
        if (i1Var != null) {
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initMoreBtn$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
