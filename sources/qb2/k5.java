package qb2;

import java.util.List;

/* loaded from: classes3.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n5 f334561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb5.n f334562e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(n5 n5Var, vb5.n nVar) {
        super(0);
        this.f334561d = n5Var;
        this.f334562e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n5 n5Var = this.f334561d;
        List list = n5Var.f334661a;
        vb5.n nVar = this.f334562e;
        if (!list.contains(nVar)) {
            n5Var.f334661a.add(nVar);
        }
        return oh5.f0.f319900a;
    }
}
