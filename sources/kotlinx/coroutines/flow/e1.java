package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e1 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f292888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f292889e;

    public e1(j jVar, di5.p pVar) {
        this.f292888d = jVar;
        this.f292889e = pVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = this.f292888d.a(new d1(kVar, this.f292889e), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
