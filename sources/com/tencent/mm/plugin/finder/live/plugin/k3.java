package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f107125d;

    public k3(l3 l3Var) {
        this.f107125d = l3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.widget.qy qyVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$updateLiveTask$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y62.da daVar = y62.ta.f431769x;
        l3 l3Var = this.f107125d;
        daVar.c(l3Var.S0(), yc2.q1.G2, null);
        y62.ta taVar = (y62.ta) l3Var.T0(y62.ta.class);
        if (taVar != null && (qyVar = taVar.f431771n) != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.J(qyVar, null, false, 0, 7, null);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Long lValueOf = Long.valueOf(nt0.kc.c());
        Context context = l3Var.f106919f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        g0Var.c(22748, 3, 2, lValueOf, np2.c.e(context));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$updateLiveTask$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
