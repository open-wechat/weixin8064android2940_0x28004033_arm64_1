package th1;

import java.util.List;

/* loaded from: classes7.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final u0 f364540d = new u0();

    public u0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List listD0;
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof e2)) {
            int iOrdinal = ((e2) dVar).f364452a.ordinal();
            if (iOrdinal == 0) {
                listD0 = ph5.n0.D0(state.f364426m, new s0());
            } else if (iOrdinal == 1) {
                listD0 = ph5.n0.D0(state.f364426m, new q0());
            } else if (iOrdinal == 2) {
                listD0 = ph5.n0.D0(state.f364426m, new t0());
            } else if (iOrdinal == 3) {
                listD0 = ph5.n0.D0(state.f364426m, new r0());
            }
            state.f364425i = true;
            state.f364426m = listD0;
        }
        return oh5.f0.f319900a;
    }
}
