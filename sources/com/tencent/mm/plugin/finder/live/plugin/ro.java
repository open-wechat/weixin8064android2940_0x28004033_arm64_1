package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class ro implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ to f108156d;

    /* renamed from: e */
    public final /* synthetic */ qd2.v f108157e;

    public ro(to toVar, qd2.v vVar) {
        this.f108156d = toVar;
        this.f108157e = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        to toVar = this.f108156d;
        String str = toVar.f108443i;
        StringBuilder sb6 = new StringBuilder("close promote, url:");
        qd2.v vVar = this.f108157e;
        sb6.append(vVar.A);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        w62.c.c(w62.c.f389175a, toVar.f108439e, 2, 8, vVar.A, 0, null, 0, 0, null, 0, 1008, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(4, Long.valueOf(vVar.f335623d));
            qx1Var.set(0, 8);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(vVar.f335639v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
