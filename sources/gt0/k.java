package gt0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k implements kotlinx.coroutines.flow.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f255674d;

    public k(kotlinx.coroutines.flow.j jVar) {
        this.f255674d = jVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f255674d.a(new j(kVar), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
