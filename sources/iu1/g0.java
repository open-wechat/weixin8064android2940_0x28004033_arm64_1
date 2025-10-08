package iu1;

import b1.q0;
import b1.r1;
import ph5.n0;

/* loaded from: classes12.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f272480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(r1 r1Var, int i16) {
        super(0);
        this.f272480d = r1Var;
        this.f272481e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        b1.l0 l0VarF = this.f272480d.f();
        int iA = l0VarF.a();
        b1.k kVar = (b1.k) n0.i0(l0VarF.b());
        return Boolean.valueOf((kVar != null ? ((q0) kVar).f10774c : 0) + 1 > iA - this.f272481e);
    }
}
