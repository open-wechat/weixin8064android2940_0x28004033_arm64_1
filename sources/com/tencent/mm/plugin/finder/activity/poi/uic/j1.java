package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class j1 implements c75.x {
    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MicroMsg.FinderPoiTabUIC", "onItemClick position:" + i16, null);
        l22.d dVar = (l22.d) holder.f20435i;
        dVar.f295303e.a(i16);
        dVar.f295303e.notifyObservers();
        adapter.notifyDataSetChanged();
    }
}
