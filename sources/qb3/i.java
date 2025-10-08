package qb3;

import pb3.r0;
import pb3.s0;

/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f335208d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f335209e;

    public i(int i16, di5.l creator) {
        kotlin.jvm.internal.o.g(creator, "creator");
        this.f335208d = i16;
        this.f335209e = creator;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        r0 r0Var = s0.f326480a;
        return r0Var.a(scope, r0Var.b(this.f335208d, request, this.f335209e));
    }
}
