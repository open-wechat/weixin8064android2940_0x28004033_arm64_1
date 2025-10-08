package i1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f266142d;

    /* renamed from: e */
    public final /* synthetic */ r f266143e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f266143e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q qVar = new q(this.f266143e, continuation);
        qVar.f266142d = obj;
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return kotlinx.coroutines.l.d((x0) this.f266142d, null, null, new p(this.f266143e, null), 3, null);
    }
}
