package pl3;

/* loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final u2 f328315d = new u2();

    public u2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ol3.b state = (ol3.b) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof ol3.a)) {
            state.f320521f = ((ol3.a) dVar).f320519b;
        }
        return oh5.f0.f319900a;
    }
}
