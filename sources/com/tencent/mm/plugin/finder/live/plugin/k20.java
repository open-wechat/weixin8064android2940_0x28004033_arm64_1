package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class k20 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l20 f107123d;

    /* renamed from: e */
    public final /* synthetic */ qd2.c0 f107124e;

    public k20(l20 l20Var, qd2.c0 c0Var) {
        this.f107123d = l20Var;
        this.f107124e = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l20 l20Var = this.f107123d;
        com.tencent.mm.sdk.platformtools.m2.j(l20Var.f107261i, "close promote", null);
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar = l20Var.f107257e;
        md2.k4 k4Var = md2.k4.f304092a;
        qd2.c0 c0Var = this.f107124e;
        w62.c.c(cVar, eVar, 2, 15, ah0.v.t(k4Var.f0(c0Var.f335572v)), 0, null, 0, 1, null, 0, j61.w0.CTRL_INDEX, null);
        aj0.c cVar2 = l20Var.f107258f;
        aj0.b bVar = aj0.b.H2;
        Bundle bundle = new Bundle();
        qx1 qx1Var = new qx1();
        qx1Var.set(4, Long.valueOf(c0Var.f335623d));
        qx1Var.set(0, 20);
        qx1Var.set(2, new com.tencent.mm.protobuf.g(c0Var.f335572v.toByteArray()));
        bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
        cVar2.statusChange(bVar, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
