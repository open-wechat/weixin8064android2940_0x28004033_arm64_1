package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class ex implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fx f106574d;

    /* renamed from: e */
    public final /* synthetic */ qd2.x f106575e;

    public ex(fx fxVar, qd2.x xVar) {
        this.f106574d = fxVar;
        this.f106575e = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fx fxVar = this.f106574d;
        String str = fxVar.f106675i;
        StringBuilder sb6 = new StringBuilder("close promote, url:");
        qd2.x xVar = this.f106575e;
        sb6.append(xVar.f335645v.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        w62.c.c(w62.c.f389175a, fxVar.f106671e, 2, 2, null, 0, null, 0, 0, null, 0, 1016, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(4, Long.valueOf(xVar.f335623d));
            qx1Var.set(0, 2);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(xVar.f335645v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
