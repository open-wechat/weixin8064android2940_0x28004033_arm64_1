package b35;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f11830d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(g1 g1Var) {
        super(1);
        this.f11830d = g1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            state.f419611p.addAll((HashSet) ((oh5.n) this.f11830d.f11738h).getValue());
        }
        return oh5.f0.f319900a;
    }
}
