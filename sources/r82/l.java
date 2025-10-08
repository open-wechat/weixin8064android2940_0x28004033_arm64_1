package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f343244d;

    public l(q qVar) {
        this.f343244d = qVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.a0 a0Var = (ae2.a0) obj;
        if (a0Var != null) {
            this.f343244d.P3().c(a0Var);
        }
        return oh5.f0.f319900a;
    }
}
