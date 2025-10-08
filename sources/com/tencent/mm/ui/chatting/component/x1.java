package com.tencent.mm.ui.chatting.component;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class x1 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f188320d;

    public x1(g2 g2Var) {
        this.f188320d = g2Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        g2 g2Var = this.f188320d;
        if (((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) g2Var.f186947d.f315255c.a(hx4.g.class))).f187076s) {
            g2Var.f187413o = cu0.r.p(((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) g2Var.f186947d.f315255c.a(hx4.g.class))).f187066f);
        } else {
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String strV = g2Var.f186947d.v();
            ((hw.a) iVar).getClass();
            g2Var.f187413o = nt0.s1.x(strV, false);
        }
        if (g2Var.f187406e) {
            nt0.s1.a(g2Var.f186947d.v(), g2Var.f187407f);
        } else {
            ((HashMap) g2Var.f187407f).clear();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        g2Var.f186947d.G();
    }
}
