package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;

/* loaded from: classes2.dex */
public final class l1 implements c75.x {
    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        u22.b bVar = (u22.b) holder.f20435i;
        bVar.f369186e.a(i16);
        bVar.f369186e.notifyObservers();
        adapter.notifyDataSetChanged();
    }
}
