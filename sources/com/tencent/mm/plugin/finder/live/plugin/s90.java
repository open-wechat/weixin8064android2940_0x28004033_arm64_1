package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s90 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w90 f108239d;

    /* renamed from: e */
    public final /* synthetic */ gf5.m20 f108240e;

    /* renamed from: f */
    public final /* synthetic */ qd2.g0 f108241f;

    public s90(w90 w90Var, gf5.m20 m20Var, qd2.g0 g0Var) {
        this.f108239d = w90Var;
        this.f108240e = m20Var;
        this.f108241f = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        v40 v40Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w62.c cVar = w62.c.f389175a;
        w90 w90Var = this.f108239d;
        tb2.e eVar = w90Var.f108830e;
        gf5.m20 m20Var = this.f108240e;
        String strB = m20Var != null ? m20Var.b() : null;
        if (strB == null) {
            strB = "";
        }
        w62.c.c(cVar, eVar, 5, 12, strB, 0, null, 0, 5, null, 0, j61.w0.CTRL_INDEX, null);
        md2.k4 k4Var = md2.k4.f304092a;
        boolean z16 = k4Var.Z1(w90Var.f108829d) && !k4Var.A1();
        String str = w90Var.f108833h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "click bubble, isVisitorLandscape = " + z16, null);
        qd2.g0 g0Var = this.f108241f;
        if (!z16 || com.tencent.mm.ui.oj.a0()) {
            gf5.m20 m20VarS0 = k4Var.S0(g0Var.f335584v);
            if (m20VarS0 != null) {
                ViewGroup viewGroup = w90Var.f108834i;
                if (viewGroup == null) {
                    kotlin.jvm.internal.o.o("root");
                    throw null;
                }
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                k4Var.s2(context, m20VarS0, gf5.vc0.TingScene_Live_CategoryBubble);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[jumpTing] play info null!", null);
            }
        } else {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            if (k0Var != null && (v40Var = (v40) k0Var.getPlugin(v40.class)) != null) {
                Bundle bundle = new Bundle();
                bundle.putByteArray("POST_TING_PORTRAIT_DATA", g0Var.f335584v.toByteArray());
                v40Var.n1("POST_TING_PORTRAIT", bundle);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
