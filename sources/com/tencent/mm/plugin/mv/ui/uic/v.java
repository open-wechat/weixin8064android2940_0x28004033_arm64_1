package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;

/* loaded from: classes4.dex */
public final class v implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f142667d;

    public v(b bVar) {
        this.f142667d = bVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        ab3.j jVar = (ab3.j) holder.f20435i;
        ft4.s sVarB3 = this.f142667d.B3();
        hb3.c cVar = hb3.c.f260462e;
        kotlin.jvm.internal.o.d(jVar);
        sVarB3.v(new hb3.d(cVar, jVar));
    }
}
