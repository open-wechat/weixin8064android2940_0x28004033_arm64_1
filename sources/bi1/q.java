package bi1;

import f74.n8;
import vj.ka;

/* loaded from: classes9.dex */
public final class q implements n8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f16279a;

    public q(a0 a0Var) {
        this.f16279a = a0Var;
    }

    @Override // f74.n8
    public void a(ka currentState, ka oldState) {
        kotlin.jvm.internal.o.g(currentState, "currentState");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        currentState.toString();
        oldState.toString();
        ah0.v.V(new p(this.f16279a, currentState));
    }
}
