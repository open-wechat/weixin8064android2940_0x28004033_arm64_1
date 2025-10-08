package qe0;

import gk.e0$$a;

/* loaded from: classes13.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f335978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gf0.k f335979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, gf0.k kVar) {
        super(0);
        this.f335978d = yVar;
        this.f335979e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        x0 x0Var = this.f335978d.f335984e;
        if (x0Var != null) {
            gk.e0.F(((e0$$a) x0Var).f247776a, this.f335979e);
        }
        return oh5.f0.f319900a;
    }
}
