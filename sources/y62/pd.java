package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pd implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f431477d;

    public pd(xd xdVar) {
        this.f431477d = xdVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public final Object emit(Object obj, Continuation continuation) {
        yj2.u uVar;
        if ((obj instanceof uo.h) && (uVar = this.f431477d.f432150q) != null) {
            uVar.b((uo.h) obj);
        }
        return oh5.f0.f319900a;
    }
}
