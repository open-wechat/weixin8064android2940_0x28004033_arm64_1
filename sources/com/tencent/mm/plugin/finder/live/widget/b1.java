package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f111299d;

    public b1(i1 i1Var) {
        this.f111299d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f111299d;
        i1Var.getClass();
        boolean zL = rg0.j1.u().l();
        Activity activity = i1Var.f112032d;
        if (zL) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) activity, 1, false);
            i1Var2.f198461i = new e1(i1Var);
            i1Var2.f198469q = new f1(i1Var);
            i1Var2.A = new g1(i1Var);
            i1Var2.u();
        } else {
            tw4.u7.l(activity);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
