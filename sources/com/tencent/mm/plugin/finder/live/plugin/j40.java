package com.tencent.mm.plugin.finder.live.plugin;

import wq4.sd5;

/* loaded from: classes.dex */
public final class j40 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f107046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j40(v40 v40Var) {
        super(1);
        this.f107046d = v40Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kotlinx.coroutines.q2 q2Var;
        qd2.t item = (qd2.t) obj;
        kotlin.jvm.internal.o.g(item, "item");
        v40 v40Var = this.f107046d;
        com.tencent.mm.sdk.platformtools.m2.j(v40Var.f108630s, "[onBubbleContentClick] itemId = " + item.f335623d, null);
        if (v40Var.G.contains(item.getClass()) && (q2Var = v40Var.C) != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        y62.gr grVar = (y62.gr) v40Var.T0(y62.gr.class);
        if (grVar != null) {
            sd5 sd5Var = new sd5();
            sd5Var.set(0, Long.valueOf(item.f335623d));
            sd5Var.set(2, 1);
            sd5Var.set(1, 2);
            sd5Var.set(3, item.f335635s);
            grVar.O3(sd5Var);
        }
        com.tencent.mm.protobuf.g gVar = item.f335635s;
        com.tencent.mm.sdk.platformtools.m2.j("kenneth_PromoteReport", "[reportClick] reportExtBuff:".concat(gVar != null ? new String(gVar.g(), wk5.c.f393260a) : ""), null);
        return oh5.f0.f319900a;
    }
}
