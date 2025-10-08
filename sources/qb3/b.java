package qb3;

import pb3.v0;

/* loaded from: classes.dex */
public abstract class b extends a {
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public final kotlinx.coroutines.flow.j a(us4.i scope, c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        return d(scope, (v0) request);
    }

    public abstract kotlinx.coroutines.flow.j d(us4.i iVar, v0 v0Var);

    public abstract void e();
}
