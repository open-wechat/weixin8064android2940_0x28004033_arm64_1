package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.View;
import wq4.tb2;

/* loaded from: classes2.dex */
public final class pb implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ vb f117228d;

    public pb(vb vbVar) {
        this.f117228d = vbVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 >= 0) {
            vb vbVar = this.f117228d;
            if (i16 < vbVar.B3().getDataList().size()) {
                sf2.j5 j5Var = (sf2.j5) vbVar.B3().getDataList().get(i16);
                if (j5Var instanceof c42.a) {
                    com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    Context context = holder.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    c42.a aVar = (c42.a) j5Var;
                    long j16 = aVar.f19512d.getLong(0);
                    tb2 tb2Var = aVar.f19512d;
                    j0Var.Md(context, null, j16, 0L, tb2Var.getInteger(8), tb2Var != null ? tb2Var.getString(1) : null, null, 0L, -1);
                }
            }
        }
    }
}
