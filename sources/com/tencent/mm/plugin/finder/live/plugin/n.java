package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f107487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.h0 f107488e;

    public n(o oVar, qd2.h0 h0Var) {
        this.f107487d = oVar;
        this.f107488e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdBubble$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f107487d;
        di5.l lVar = oVar.f107662g;
        qd2.h0 h0Var = this.f107488e;
        if (lVar != null) {
            lVar.invoke(h0Var);
        }
        w62.c.c(w62.c.f389175a, oVar.f107660e, 5, 4, ah0.v.t(h0Var.f335587w), h0Var.F, null, 0, 0, null, 0, 992, null);
        if (((zd2.v0) oVar.f107660e.a(zd2.v0.class)).C4()) {
            aj0.c cVar = oVar.f107661f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
            if (k0Var != null && (tVar = (ul2.t) k0Var.getPlugin(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.b();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(oVar.f107664i, "needJump:" + h0Var.f335626g, null);
        if (h0Var.f335626g) {
            zd2.x0 x0Var = (zd2.x0) oVar.f107660e.a(zd2.x0.class);
            long j16 = x0Var.f444313m;
            long j17 = x0Var.f444317q.getLong(0);
            String strE = np2.c.e(oVar.f107659d);
            tb2.e eVar = oVar.f107660e;
            new i62.s(j16, j17, 4, strE, ((zd2.x0) eVar.a(zd2.x0.class)).f444314n, h0Var.f335625f, new com.tencent.mm.protobuf.g(h0Var.f335586v.toByteArray()), md2.k4.f304092a.j1(eVar, Long.valueOf(h0Var.f335587w)), ((zd2.x0) eVar.a(zd2.x0.class)).f444322v, null, 512, null).j().K(new m(h0Var, oVar));
        } else {
            j jVar = o.f107658n;
            ViewGroup viewGroup = oVar.f107665m;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jVar.a(context, oVar.f107660e, oVar.f107664i, h0Var);
            if (oVar.f107661f.getLiveRole() == 0) {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0 p0Var = (yc2.p0) mVarC;
                yc2.u3 u3Var = yc2.u3.f434608f;
                String strValueOf = String.valueOf(h0Var.f335587w);
                wq4.h3 h3Var = h0Var.f335588x;
                String str = (h3Var == null || (string = h3Var.getString(3)) == null) ? "" : string;
                String strValueOf2 = String.valueOf(h0Var.f335587w);
                String str2 = h0Var.E;
                yc2.p0.Zb(p0Var, u3Var, null, strValueOf, str, strValueOf2, str2 == null ? "" : str2, h0Var.F, h0Var.G, null, null, null, null, false, null, 16128, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdBubble$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
