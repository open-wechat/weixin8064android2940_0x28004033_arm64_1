package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z1 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f293114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f293115e;

    public z1(j jVar, di5.p pVar) {
        this.f293114d = jVar;
        this.f293115e = pVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = this.f293114d.a(new y1(kVar, this.f293115e), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
