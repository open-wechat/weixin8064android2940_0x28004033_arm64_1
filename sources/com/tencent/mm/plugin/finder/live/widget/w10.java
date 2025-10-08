package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f113494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k20 f113495e;

    public w10(com.tencent.mm.ui.widget.dialog.v1 v1Var, k20 k20Var) {
        this.f113494d = v1Var;
        this.f113495e = k20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$resetBottomSheet$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113494d.o();
        k20 k20Var = this.f113495e;
        k20Var.H = false;
        if (k20Var.C == k20Var.E) {
            k20Var.t();
        }
        k20Var.C = -1;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$resetBottomSheet$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
