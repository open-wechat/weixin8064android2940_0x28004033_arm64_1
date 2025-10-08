package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f371242d = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(this.f371242d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v3 v3Var = (v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c4 c4Var = this.f371242d;
        if (c4Var.f370895q.isInitialized()) {
            ((f85.j) c4Var.f370895q.getValue()).a();
        }
        return oh5.f0.f319900a;
    }
}
