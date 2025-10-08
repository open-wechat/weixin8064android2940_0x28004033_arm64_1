package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q0 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f293022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f293023e;

    public q0(j jVar, int i16) {
        this.f293022d = jVar;
        this.f293023e = i16;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = this.f293022d.a(new s0(new kotlin.jvm.internal.f0(), this.f293023e, kVar), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
