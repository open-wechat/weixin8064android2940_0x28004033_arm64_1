package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.View;
import gf5.vc0;

/* loaded from: classes2.dex */
public final class uj implements c75.x {
    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        nj2.e eVar = (nj2.e) holder.f20435i;
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.assist.j0.eh((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, nj2.a.a(eVar.f311863d), vc0.TingScene_FinderProfileCategory, false, false, 24, null);
    }
}
