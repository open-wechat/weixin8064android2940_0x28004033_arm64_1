package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class y2 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f188357d;

    public y2(w2 w2Var) {
        this.f188357d = w2Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingBypComponent", "onNotifyChange " + str, null);
        if (!u0Var.f264842a.equals("FinderContact")) {
            String str2 = u0Var.f264842a;
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            if (!str2.equals("FinderMsgContactStorage")) {
                return;
            }
        }
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        w2 w2Var = this.f188357d;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) h7VarR).n(w2Var.f186947d.v(), true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.S0())) {
            d3VarN.U1(w2Var.f186947d.s().S0());
        }
        w2Var.f186947d.O(d3VarN, null);
        ((tb) ((hx4.r0) w2Var.f186947d.f315255c.a(hx4.r0.class))).B();
        ((tb) ((hx4.r0) w2Var.f186947d.f315255c.a(hx4.r0.class))).F0(true);
        w2Var.f186947d.G();
        w2Var.B();
        w2Var.i0();
    }
}
