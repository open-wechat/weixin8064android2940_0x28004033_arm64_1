package com.tencent.mm.ui.chatting.component;

import android.text.TextUtils;

/* loaded from: classes7.dex */
public class s1 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f188062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1 f188063b;

    public s1(t1 t1Var, String str) {
        this.f188063b = t1Var;
        this.f188062a = str;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        t1 t1Var = this.f188063b;
        t1Var.f188097d.f186947d.f315259g.b();
        if (!TextUtils.equals(this.f188062a, r2.v())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionCallbackFunc", "talker has changed, return", null);
            return;
        }
        g2 g2Var = t1Var.f188097d;
        if (com.tencent.mm.sdk.platformtools.x8.U0(g2Var.f186947d.g())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionCallbackFunc", "cpan[refresh top btn]", null);
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String strV = g2Var.f186947d.v();
            ((hw.a) iVar).getClass();
            g2Var.f187413o = nt0.s1.x(strV, false);
            ((tb) ((hx4.r0) g2Var.f186947d.f315255c.a(hx4.r0.class))).A0();
        }
    }
}
