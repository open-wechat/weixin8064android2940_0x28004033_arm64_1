package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class x3 implements com.tencent.mm.ui.tools.j7 {

    /* renamed from: d, reason: collision with root package name */
    public String f188322d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e5 f188323e;

    public x3(e5 e5Var) {
        this.f188323e = e5Var;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 21L, 1L, true);
        e5 e5Var = this.f188323e;
        if (((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class))).R) {
            ((tg) ((hx4.l1) e5Var.f186947d.f315255c.a(hx4.l1.class))).j0();
            e5Var.f187305e.setVisibility(8);
        }
        e5Var.f186947d.f315257e.T();
        ix4.f0.f274998a.b(e5Var.k0(), oa.a.SEARCH, e5Var.f186947d.v());
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        e5 e5Var = this.f188323e;
        hx4.l1 l1Var = (hx4.l1) e5Var.f186947d.f315255c.a(hx4.l1.class);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            tg tgVar = (tg) l1Var;
            if (tgVar.f188149o) {
                com.tencent.mm.ui.chatting.x6 x6Var = tgVar.f188153s;
                if (x6Var != null) {
                    x6Var.f193292q = "";
                    if (!com.tencent.mm.sdk.platformtools.x8.K0("")) {
                        x6Var.c();
                        x6Var.q();
                    }
                }
                tgVar.i0(-1);
            } else if (!e5Var.f187307g) {
                tgVar.k0();
                e5Var.f187305e.setVisibility(8);
            } else if (this.f188322d != null) {
                tgVar.k0();
                e5Var.f187305e.setVisibility(0);
                e5Var.f187305e.c(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class))).G0());
            }
        } else {
            e5Var.f187305e.setVisibility(8);
            tg tgVar2 = (tg) l1Var;
            tgVar2.j0();
            com.tencent.mm.ui.chatting.x6 x6Var2 = tgVar2.f188153s;
            if (x6Var2 != null) {
                x6Var2.f193292q = str;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    x6Var2.c();
                    x6Var2.q();
                }
            }
        }
        this.f188322d = str;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        e5 e5Var = this.f188323e;
        hx4.w wVar = (hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class);
        if (((com.tencent.mm.ui.chatting.adapter.k) wVar).R) {
            ((tg) ((hx4.l1) e5Var.f186947d.f315255c.a(hx4.l1.class))).k0();
            e5Var.f187305e.setVisibility(0);
            e5Var.f187305e.c(((com.tencent.mm.ui.chatting.adapter.k) wVar).G0());
        }
        e5Var.f186947d.e().N0();
        e5Var.f186947d.f315257e.d0();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
