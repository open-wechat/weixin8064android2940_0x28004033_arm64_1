package qb2;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f334656e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(e4 e4Var, oh5.l lVar) {
        super(0);
        this.f334655d = e4Var;
        this.f334656e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        r62.p pVar = (r62.p) this.f334655d.l(r62.p.class);
        oh5.l lVar = this.f334656e;
        pVar.B3((LinkedList) lVar.f319907d, (LinkedList) lVar.f319908e);
        xi0.h.f423953a.b();
        return oh5.f0.f319900a;
    }
}
