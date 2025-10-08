package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f371250d = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w3(this.f371250d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w3 w3Var = (w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f371250d.f370893o.a();
        return oh5.f0.f319900a;
    }
}
