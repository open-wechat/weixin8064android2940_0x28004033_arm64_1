package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import wq4.jo1;

/* loaded from: classes.dex */
public final class th implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ uh f113211d;

    public th(uh uhVar) {
        this.f113211d = uhVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        ah ahVar;
        ah ahVar2;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        ge2.d dVar = (ge2.d) holder.f20435i;
        ge2.c cVar = ge2.d.f237729f;
        kotlin.jvm.internal.o.d(dVar);
        jo1 jo1VarA = cVar.a(dVar);
        oh5.f0 f0Var = null;
        if (jo1VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveFansModifySettingWidget", "gift null, do nothing", null);
            return;
        }
        uh uhVar = this.f113211d;
        if (uhVar.f113313p == null) {
            Context context = uhVar.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ah ahVar3 = new ah(context);
            ahVar3.setBackClickListener(new sh(uhVar));
            uhVar.f113313p = ahVar3;
        }
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = uhVar.getBasePlugin();
        if (basePlugin != null && (ahVar2 = uhVar.f113313p) != null) {
            ahVar2.a(basePlugin);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null && (ahVar = uhVar.f113313p) != null) {
            ahVar.setScope(uhVar.getScope());
        }
        ah ahVar4 = uhVar.f113313p;
        if (ahVar4 != null) {
            ahVar4.h(uhVar.f113314q, dVar.f237730d, jo1VarA, dVar.f237731e);
        }
    }
}
