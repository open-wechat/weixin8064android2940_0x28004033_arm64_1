package mf1;

import bv4.n0;
import java.util.List;
import jt.q0;
import jt.s0;

/* loaded from: classes13.dex */
public final class p {

    /* renamed from: a */
    public final q0 f304758a;

    public p(f4.a audioRouteConsumer) {
        kotlin.jvm.internal.o.g(audioRouteConsumer, "audioRouteConsumer");
        q0 q0Var = new q0(audioRouteConsumer, 1);
        this.f304758a = q0Var;
        ((jk.g) ((s0) n0.c(s0.class))).aa(q0Var);
    }

    public final List a() {
        return ((jk.g) ((s0) n0.c(s0.class))).ob();
    }

    public final void b() {
        bv4.m mVarC = n0.c(s0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s0.kg((s0) mVarC, 0, null, 2, null);
        ((jk.g) ((s0) n0.c(s0.class))).cb(this.f304758a);
        ((jk.g) ((s0) n0.c(s0.class))).release();
    }

    public final boolean c(int i16, boolean z16) {
        ((jk.g) ((s0) n0.c(s0.class))).lb(i16, z16);
        return true;
    }
}
