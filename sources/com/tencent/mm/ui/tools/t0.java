package com.tencent.mm.ui.tools;

import com.tencent.mm.autogen.events.BizDeleteContactEvent;

/* loaded from: classes7.dex */
public class t0 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vj.o f197411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f197412e;

    public t0(vj.o oVar, String str) {
        this.f197411d = oVar;
        this.f197412e = str;
    }

    @Override // nt0.n9
    public boolean a() {
        return u0.f197430a;
    }

    @Override // nt0.n9
    public void c() {
        boolean zY0 = this.f197411d.Y0();
        String str = this.f197412e;
        if (zY0) {
            com.tencent.mm.storage.w wVarDa = ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).da();
            wVarDa.getClass();
            com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3(str);
            p3Var.W1("officialaccounts");
            wVarDa.a(p3Var, q3VarGa);
            BizDeleteContactEvent bizDeleteContactEvent = new BizDeleteContactEvent();
            bizDeleteContactEvent.f51349g.getClass();
            bizDeleteContactEvent.e();
        }
        bu0.x2.Ka().e(str);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().k(str);
    }
}
