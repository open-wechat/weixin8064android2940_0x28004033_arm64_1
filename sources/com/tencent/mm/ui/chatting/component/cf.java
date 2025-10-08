package com.tencent.mm.ui.chatting.component;

@ym.c(exportInterface = hx4.c1.class)
/* loaded from: classes7.dex */
public final class cf extends a implements hx4.c1 {
    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        com.tencent.mm.storage.d3 d3VarS;
        super.I(cVar);
        if (com.tencent.mm.storage.d3.g4(this.f186947d.v()) && (d3VarS = this.f186947d.s()) != null) {
            ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).fa(d3VarS.V0(), d3VarS.O0(), 1);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        rd5.u0 u0Var = rd5.t0.f344539d;
        bf bfVar = new bf(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(bfVar, 200L, false);
    }
}
