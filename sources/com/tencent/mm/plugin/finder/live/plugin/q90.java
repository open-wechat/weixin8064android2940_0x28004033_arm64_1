package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes.dex */
public final class q90 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w90 f107962d;

    /* renamed from: e */
    public final /* synthetic */ gf5.m20 f107963e;

    /* renamed from: f */
    public final /* synthetic */ qd2.g0 f107964f;

    public q90(w90 w90Var, gf5.m20 m20Var, qd2.g0 g0Var) {
        this.f107962d = w90Var;
        this.f107963e = m20Var;
        this.f107964f = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w90 w90Var = this.f107962d;
        com.tencent.mm.sdk.platformtools.m2.j(w90Var.f108833h, "close promote", null);
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar = w90Var.f108830e;
        gf5.m20 m20Var = this.f107963e;
        String strB = m20Var != null ? m20Var.b() : null;
        w62.c.c(cVar, eVar, 2, 12, strB == null ? "" : strB, 0, null, 0, 1, null, 0, j61.w0.CTRL_INDEX, null);
        aj0.c cVar2 = w90Var.f108831f;
        aj0.b bVar = aj0.b.H2;
        Bundle bundle = new Bundle();
        qx1 qx1Var = new qx1();
        qd2.g0 g0Var = this.f107964f;
        qx1Var.set(4, Long.valueOf(g0Var.f335623d));
        qx1Var.set(0, 19);
        qx1Var.set(2, new com.tencent.mm.protobuf.g(g0Var.f335584v.toByteArray()));
        bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
        cVar2.statusChange(bVar, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
