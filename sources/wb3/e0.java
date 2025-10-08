package wb3;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f390340d = new e0();

    public e0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f60.b0 state = (f60.b0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof g60.e)) {
            state.f226069e = new WeakReference(((g60.e) dVar).f236170b.f221300b);
        }
        return oh5.f0.f319900a;
    }
}
