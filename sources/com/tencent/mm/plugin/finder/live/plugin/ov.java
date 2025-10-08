package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class ov implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rv f107755d;

    /* renamed from: e */
    public final /* synthetic */ qd2.a0 f107756e;

    public ov(rv rvVar, qd2.a0 a0Var) {
        this.f107755d = rvVar;
        this.f107756e = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rv rvVar = this.f107755d;
        com.tencent.mm.sdk.platformtools.m2.j(rvVar.f108180h, "close promote", null);
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar = rvVar.f108177e;
        qd2.a0 a0Var = this.f107756e;
        w62.c.c(cVar, eVar, 2, 10, String.valueOf(a0Var.f335623d), 0, null, 0, 0, null, 0, 1008, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(4, Long.valueOf(a0Var.f335623d));
            qx1Var.set(0, 14);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(a0Var.f335567v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
