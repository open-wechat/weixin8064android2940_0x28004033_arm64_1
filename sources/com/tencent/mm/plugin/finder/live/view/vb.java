package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f110335d;

    /* renamed from: e */
    public final /* synthetic */ wb f110336e;

    /* renamed from: f */
    public final /* synthetic */ long f110337f;

    public vb(View view, wb wbVar, long j16) {
        this.f110335d = view;
        this.f110336e = wbVar;
        this.f110337f = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$setAddedStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f110335d.getContext(), 1, false);
        wb wbVar = this.f110336e;
        i1Var.f198461i = new tb(wbVar);
        i1Var.f198469q = new ub(wbVar, this.f110337f);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$setAddedStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
