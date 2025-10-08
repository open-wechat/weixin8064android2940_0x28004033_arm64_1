package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public abstract class a extends ym.d implements dd, ym.l, ym.h {

    /* renamed from: d */
    public nx4.c f186947d;

    @Override // ym.h
    public void A(int i16) {
    }

    @Override // ym.l
    public void C() {
    }

    @Override // com.tencent.mm.ui.chatting.component.dd
    public void F() {
        ((v3) ((ym.j) this.f186947d.f315255c.a(ym.j.class))).c(this);
        ((e6) ((ym.k) this.f186947d.f315255c.a(ym.k.class))).f187314d.remove(this);
        k3 k3Var = (k3) ((ym.i) this.f186947d.f315255c.a(ym.i.class));
        k3Var.getClass();
        k3Var.f187638d.remove(this);
    }

    @Override // ym.l
    public void G() {
    }

    @Override // ym.l
    public void H() {
    }

    @Override // com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        this.f186947d = cVar;
        ((v3) ((ym.j) cVar.f315255c.a(ym.j.class))).b(this);
        ((e6) ((ym.k) this.f186947d.f315255c.a(ym.k.class))).f187314d.add(this);
        k3 k3Var = (k3) ((ym.i) this.f186947d.f315255c.a(ym.i.class));
        k3Var.getClass();
        k3Var.f187638d.add(this);
    }

    @Override // ym.l
    public void a() {
    }

    @Override // ym.h
    public void o(int i16, boolean z16) {
    }

    @Override // ym.l
    public void w() {
    }

    @Override // ym.l
    public void x() {
    }

    @Override // ym.l
    public void y() {
    }
}
