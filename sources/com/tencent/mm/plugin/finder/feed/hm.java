package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class hm implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pm f101072d;

    public hm(pm pmVar) {
        this.f101072d = pmVar;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.h4 h4Var = (sf2.h4) holder.f20435i;
        if (h4Var == null || h4Var.f355386e != 2) {
            return false;
        }
        wq4.xa xaVar = (wq4.xa) h4Var.f355385d.getCustom(2);
        if (xaVar != null && xaVar.getInteger(0) == 1) {
            return false;
        }
        pm pmVar = this.f101072d;
        o55.r rVar = pmVar.f102892g;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("popupMenu");
            throw null;
        }
        rVar.a();
        o55.r rVar2 = pmVar.f102892g;
        if (rVar2 != null) {
            rVar2.h(view, new nm(pmVar), new om(pmVar, h4Var, adapter, i16), TouchableLayout.f200170d, TouchableLayout.f200171e);
            return true;
        }
        kotlin.jvm.internal.o.o("popupMenu");
        throw null;
    }
}
