package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f113612d;

    public x3(z3 z3Var) {
        this.f113612d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorGameEntranceWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z3 z3Var = this.f113612d;
        aj0.c.e(z3Var.f113760e, aj0.b.f3810s2, null, 2, null);
        xc2.e.b(xc2.e.f422337a, z3Var.f113765m, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorGameEntranceWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
