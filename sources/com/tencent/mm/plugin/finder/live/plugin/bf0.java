package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes.dex */
public final class bf0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ef0 f106096d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.widget.di f106097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf0(ef0 ef0Var, com.tencent.mm.plugin.finder.live.widget.di diVar) {
        super(0);
        this.f106096d = ef0Var;
        this.f106097e = diVar;
    }

    @Override // di5.a
    public Object invoke() {
        ef0 ef0Var = this.f106096d;
        if (ef0Var.f106510t == null) {
            Context context = ef0Var.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.live.widget.eg egVar = new com.tencent.mm.plugin.finder.live.widget.eg(context);
            egVar.a(ef0Var);
            ef0Var.f106510t = egVar;
        }
        com.tencent.mm.plugin.finder.live.widget.eg egVar2 = ef0Var.f106510t;
        if (egVar2 != null) {
            com.tencent.mm.ui.widget.dialog.v1 bottomSheet = this.f106097e.getBottomSheet();
            int i16 = com.tencent.mm.plugin.finder.live.widget.eg.U;
            egVar2.h(bottomSheet, false);
        }
        return oh5.f0.f319900a;
    }
}
