package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final th5.l f4264d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f4265e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f4266f;

    public u0(kotlinx.coroutines.flow.k kVar, th5.l lVar) {
        this.f4264d = lVar;
        this.f4265e = kotlinx.coroutines.internal.r0.b(lVar);
        this.f4266f = new t0(kVar, null);
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objA = h.a(this.f4264d, obj, this.f4265e, this.f4266f, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
