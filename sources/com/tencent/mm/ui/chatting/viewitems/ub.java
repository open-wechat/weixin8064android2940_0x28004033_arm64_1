package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class ub implements r55.q {

    /* renamed from: a, reason: collision with root package name */
    public final r55.t f192794a;

    public ub(r55.t tVar) {
        this.f192794a = tVar;
    }

    @Override // r55.q
    public void a() {
        r55.t tVar = this.f192794a;
        if (tVar.f342666h) {
            tVar.j(Boolean.FALSE);
            return;
        }
        tVar.h();
        tVar.I = true;
        tVar.d();
        tVar.H = true;
        tVar.e();
        r55.r rVar = tVar.f342665g;
        if (rVar != null) {
            rVar.a();
        }
    }
}
