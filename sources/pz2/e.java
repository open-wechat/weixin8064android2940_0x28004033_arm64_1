package pz2;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import x25.f0;
import x25.l0;

/* loaded from: classes.dex */
public final class e extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f331925d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof f0)) {
            state.f419620y = true;
        }
        return oh5.f0.f319900a;
    }
}
