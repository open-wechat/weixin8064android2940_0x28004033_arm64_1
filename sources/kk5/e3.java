package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class e3 extends o0 {
    public e3() {
        super(null);
    }

    public abstract o0 A0();

    @Override // kk5.o0
    public dk5.s U() {
        return A0().U();
    }

    public String toString() {
        jk5.m mVar = (jk5.m) ((u0) this).f291213g;
        return mVar.f280813f != jk5.s.NOT_COMPUTED && mVar.f280813f != jk5.s.COMPUTING ? A0().toString() : "<Not computed yet>";
    }

    @Override // kk5.o0
    public List u0() {
        return A0().u0();
    }

    @Override // kk5.o0
    public r1 v0() {
        return A0().v0();
    }

    @Override // kk5.o0
    public c2 w0() {
        return A0().w0();
    }

    @Override // kk5.o0
    public boolean x0() {
        return A0().x0();
    }

    @Override // kk5.o0
    public final c3 z0() {
        o0 o0VarA0 = A0();
        while (o0VarA0 instanceof e3) {
            o0VarA0 = ((e3) o0VarA0).A0();
        }
        kotlin.jvm.internal.o.e(o0VarA0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (c3) o0VarA0;
    }
}
