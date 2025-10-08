package i1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f266138d;

    /* renamed from: e */
    public final /* synthetic */ r f266139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f266139e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f266139e, continuation);
        oVar.f266138d = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f266138d;
        r rVar = this.f266139e;
        kotlinx.coroutines.l.d(x0Var, null, null, new l(rVar, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new m(rVar, null), 3, null);
        return kotlinx.coroutines.l.d(x0Var, null, null, new n(rVar, null), 3, null);
    }
}
