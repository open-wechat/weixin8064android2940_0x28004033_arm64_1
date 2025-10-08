package o84;

import ah0.v;
import b94.n2;
import b94.r2;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c extends r2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f317327d;

    public c(e eVar) {
        this.f317327d = eVar;
    }

    @Override // do5.o
    public void F0(hc0 hc0Var, kc0 state, ic0 event, jc0 jc0Var) {
        o.g(state, "state");
        o.g(event, "event");
        v.V(new b(state, this.f317327d));
    }

    @Override // b94.r2, b94.q2
    public void Z(n2 n2Var) {
    }
}
