package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f293021d;

    public q(Object obj) {
        this.f293021d = obj;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objEmit = kVar.emit(this.f293021d, continuation);
        return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
    }
}
