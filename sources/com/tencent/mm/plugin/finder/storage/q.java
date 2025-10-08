package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.l92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class q implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f120250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hd0 f120251e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderContact f120252f;

    public q(r rVar, hd0 hd0Var, FinderContact finderContact) {
        this.f120250d = rVar;
        this.f120251e = hd0Var;
        this.f120252f = finderContact;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        b32.g gVar;
        b32.s1 s1VarB;
        l92 req = (l92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        this.f120250d.f120310b.remove(this);
        hd0 hd0Var = this.f120251e;
        if (hd0Var != null) {
            hd0Var.a(ret.getInteger(1) == 0);
        }
        if (ret.getInteger(1) == 0 && req.getInteger(1) == 0 && (s1VarB = (gVar = b32.h.f11556a).b(this.f120252f.getUsername())) != null) {
            s1VarB.field_extFlag &= -16385;
            gVar.o(s1VarB);
        }
    }
}
