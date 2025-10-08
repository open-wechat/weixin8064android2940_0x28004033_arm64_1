package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class so implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ to f108307d;

    /* renamed from: e */
    public final /* synthetic */ qd2.v f108308e;

    public so(to toVar, qd2.v vVar) {
        this.f108307d = toVar;
        this.f108308e = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v40 v40Var;
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        to toVar = this.f108307d;
        di5.l lVar = toVar.f108441g;
        qd2.v vVar = this.f108308e;
        if (lVar != null) {
            lVar.invoke(vVar);
        }
        w62.c.c(w62.c.f389175a, toVar.f108439e, 5, 8, vVar.A, 0, null, 0, 0, null, 0, 1008, null);
        if (((zd2.v0) toVar.f108439e.a(zd2.v0.class)).C4()) {
            aj0.c cVar = toVar.f108440f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
            if (k0Var != null && (tVar = (ul2.t) k0Var.getPlugin(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.b();
            }
        }
        if (toVar.f108438d.getResources().getConfiguration().orientation == 2) {
            aj0.c cVar2 = toVar.f108440f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = cVar2 instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar2 : null;
            if (k0Var2 != null && (v40Var = (v40) k0Var2.getPlugin(v40.class)) != null) {
                String str = toVar.f108444m;
                Bundle bundle = new Bundle();
                bundle.putByteArray(toVar.f108445n, vVar.f335639v.toByteArray());
                v40Var.n1(str, bundle);
            }
        } else {
            to.f108437p.a(toVar.f108438d, vVar.f335639v);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveH5HalfBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
