package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w2 extends r {

    /* renamed from: i, reason: collision with root package name */
    public final b3 f293343i;

    public w2(Continuation continuation, b3 b3Var) {
        super(continuation, 1);
        this.f293343i = b3Var;
    }

    @Override // kotlinx.coroutines.r
    public Throwable h(q2 q2Var) {
        Throwable thC;
        Object objJ = this.f293343i.J();
        return (!(objJ instanceof y2) || (thC = ((y2) objJ).c()) == null) ? objJ instanceof d0 ? ((d0) objJ).f292820a : ((b3) q2Var).C() : thC;
    }

    @Override // kotlinx.coroutines.r
    public String p() {
        return "AwaitContinuation";
    }
}
