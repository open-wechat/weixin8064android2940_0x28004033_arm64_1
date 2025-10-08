package dz0;

import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes10.dex */
public final class b6 implements pl2.a {
    @Override // pl2.a
    public void a(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        ((com.tencent.mm.feature.performance.adpf.s0) ((c70.f) bv4.n0.c(c70.f.class))).ma(IAdpfState.STATE_ON_FINDER, true);
    }

    @Override // pl2.a
    public void b(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        ((com.tencent.mm.feature.performance.adpf.s0) ((c70.f) bv4.n0.c(c70.f.class))).ma(IAdpfState.STATE_ON_FINDER, false);
    }
}
