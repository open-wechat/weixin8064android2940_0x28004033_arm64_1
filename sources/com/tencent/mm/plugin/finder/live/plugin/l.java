package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f107245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.h0 f107246e;

    public l(o oVar, qd2.h0 h0Var) {
        this.f107245d = oVar;
        this.f107246e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f107245d;
        String str = oVar.f107664i;
        StringBuilder sb6 = new StringBuilder("close promote, id:");
        qd2.h0 h0Var = this.f107246e;
        sb6.append(h0Var.f335586v.getLong(0));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar = oVar.f107660e;
        kotlin.jvm.internal.o.d(eVar);
        w62.c.c(cVar, eVar, 2, 4, ah0.v.t(h0Var.f335587w), h0Var.F, null, 0, 0, null, 0, 992, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.u3 u3Var = yc2.u3.f434615o;
        String strT = ah0.v.t(h0Var.f335587w);
        wq4.h3 h3Var = h0Var.f335588x;
        String str2 = (h3Var == null || (string = h3Var.getString(3)) == null) ? "" : string;
        String strT2 = ah0.v.t(h0Var.f335587w);
        String str3 = h0Var.E;
        yc2.p0.Zb(p0Var, u3Var, null, strT, str2, strT2, str3 == null ? "" : str3, h0Var.F, h0Var.G, null, null, null, null, false, null, 16128, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(4, Long.valueOf(h0Var.f335623d));
            qx1Var.set(0, 4);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(h0Var.f335586v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
