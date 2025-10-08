package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class h60 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i60 f106818d;

    /* renamed from: e */
    public final /* synthetic */ qd2.f0 f106819e;

    public h60(i60 i60Var, qd2.f0 f0Var) {
        this.f106818d = i60Var;
        this.f106819e = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w62.c cVar = w62.c.f389175a;
        i60 i60Var = this.f106818d;
        w62.c.c(cVar, i60Var.f106961e, 2, 7, null, 0, null, 0, 0, null, 0, 1016, null);
        com.tencent.mm.sdk.platformtools.m2.j(i60Var.f106965i, "close promote", null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qd2.f0 f0Var = this.f106819e;
            qx1Var.set(4, Long.valueOf(f0Var.f335623d));
            qx1Var.set(0, 7);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(f0Var.f335580v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
