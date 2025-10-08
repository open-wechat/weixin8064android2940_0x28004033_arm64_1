package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class e0 extends c3 implements nk5.g {

    /* renamed from: e */
    public final z0 f291144e;

    /* renamed from: f */
    public final z0 f291145f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(z0 lowerBound, z0 upperBound) {
        super(null);
        kotlin.jvm.internal.o.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.o.g(upperBound, "upperBound");
        this.f291144e = lowerBound;
        this.f291145f = upperBound;
    }

    public abstract z0 D0();

    public abstract String E0(vj5.s sVar, vj5.c0 c0Var);

    @Override // kk5.o0
    public dk5.s U() {
        return D0().U();
    }

    public String toString() {
        return vj5.s.f383642c.v(this);
    }

    @Override // kk5.o0
    public List u0() {
        return D0().u0();
    }

    @Override // kk5.o0
    public r1 v0() {
        return D0().v0();
    }

    @Override // kk5.o0
    public c2 w0() {
        return D0().w0();
    }

    @Override // kk5.o0
    public boolean x0() {
        return D0().x0();
    }
}
