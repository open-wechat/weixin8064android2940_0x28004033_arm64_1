package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t0 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f293050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f293051e;

    public t0(j jVar, di5.p pVar) {
        this.f293050d = jVar;
        this.f293051e = pVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = this.f293050d.a(new v0(new kotlin.jvm.internal.c0(), kVar, this.f293051e), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
