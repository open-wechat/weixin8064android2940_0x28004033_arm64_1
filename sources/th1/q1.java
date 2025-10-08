package th1;

import java.util.HashSet;

/* loaded from: classes7.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f364525d = new q1();

    public q1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof f2)) {
            state.f364428o = 0L;
            HashSet hashSet = state.f364427n;
            if (((f2) dVar).f364459a) {
                for (z zVar : state.f364426m) {
                    state.f364428o += zVar.f364567c;
                    hashSet.add(zVar.f364565a);
                }
            } else {
                hashSet.clear();
            }
        }
        return oh5.f0.f319900a;
    }
}
