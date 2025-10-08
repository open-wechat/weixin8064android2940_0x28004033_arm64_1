package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class ui0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wi0 f108558d;

    /* renamed from: e */
    public final /* synthetic */ qd2.z f108559e;

    public ui0(wi0 wi0Var, qd2.z zVar) {
        this.f108558d = wi0Var;
        this.f108559e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wi0 wi0Var = this.f108558d;
        String str = wi0Var.f108880i;
        StringBuilder sb6 = new StringBuilder("close promote, data:");
        qd2.z zVar = this.f108559e;
        sb6.append(ah0.b0.b(zVar.f335647v));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        w62.c.c(w62.c.f389175a, wi0Var.f108876e, 2, 3, null, 0, null, 0, 0, null, 0, 1016, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(4, Long.valueOf(zVar.f335623d));
            qx1Var.set(0, 3);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(zVar.f335647v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
