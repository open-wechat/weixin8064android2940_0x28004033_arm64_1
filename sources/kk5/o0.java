package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class o0 implements ui5.a, nk5.i {

    /* renamed from: d */
    public int f291194d;

    public o0(kotlin.jvm.internal.i iVar) {
    }

    public abstract dk5.s U();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (x0() == o0Var.x0()) {
            c3 a16 = z0();
            c3 b16 = o0Var.z0();
            kotlin.jvm.internal.o.g(a16, "a");
            kotlin.jvm.internal.o.g(b16, "b");
            if (d.f291131a.b(lk5.w.f298643a, a16, b16)) {
                return true;
            }
        }
        return false;
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        return p.a(v0());
    }

    public final int hashCode() {
        int i16 = this.f291194d;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = s0.a(this) ? super.hashCode() : (((w0().hashCode() * 31) + u0().hashCode()) * 31) + (x0() ? 1 : 0);
        this.f291194d = iHashCode;
        return iHashCode;
    }

    public abstract List u0();

    public abstract r1 v0();

    public abstract c2 w0();

    public abstract boolean x0();

    public abstract o0 y0(lk5.l lVar);

    public abstract c3 z0();
}
