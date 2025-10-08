package cg3;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e implements kotlinx.coroutines.flow.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f23669d;

    public e(kotlinx.coroutines.flow.j jVar) {
        this.f23669d = jVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f23669d.a(new d(kVar), continuation);
        return objA == uh5.a.f373049d ? objA : f0.f319900a;
    }
}
