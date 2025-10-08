package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class b2 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ g2 f116615d;

    public b2(g2 g2Var) {
        this.f116615d = g2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        if (j5Var instanceof qi2.m) {
            g2 g2Var = this.f116615d;
            qi2.m mVar = (qi2.m) j5Var;
            if (kotlin.jvm.internal.o.b(np2.c.e(g2Var.getContext()), mVar.o())) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).rg(g2Var.getContext(), mVar, g2Var.isSelfFlag(), g2Var.getUsername());
            } else if (mVar.g()) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ma(g2Var.getContext(), mVar, g2Var.isSelfFlag(), g2Var.getUsername());
            } else {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).rg(g2Var.getContext(), mVar, g2Var.isSelfFlag(), g2Var.getUsername());
            }
        }
    }
}
