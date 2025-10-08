package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Context;
import android.view.View;
import wq4.yk;

/* loaded from: classes9.dex */
public final class s2 implements c75.x, c75.u {

    /* renamed from: d */
    public final /* synthetic */ v2 f145326d;

    public s2(v2 v2Var) {
        this.f145326d = v2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        hg3.w wVar = (hg3.w) holder.f20435i;
        yk ykVar = wVar.f261514d;
        int i17 = ykVar.f415285e;
        v2 v2Var = this.f145326d;
        if (i17 == 0) {
            v2Var.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) v2Var.f145397e, 1, false);
            i1Var.f198461i = new t1(wVar);
            i1Var.f198469q = new u1(v2Var, wVar, i16);
            i1Var.u();
        } else if (i17 == 1 || i17 == 2 || i17 == 5 || i17 == 6) {
            v2Var.o(ykVar, i16, -1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("ContactWidgetTabBizHeaderView", "illegal service type(" + wVar.f261514d.f415285e + "), ignore.", null);
        }
        com.tencent.mm.storage.d3 d3Var = v2Var.f145398f;
        kotlin.jvm.internal.o.d(d3Var);
        String strH1 = d3Var.h1();
        v vVar = v2Var.f145396d;
        fg3.g.b(strH1, 1100, vVar.f145383v, vVar.D, v2Var.f145397e.getIntent());
    }
}
