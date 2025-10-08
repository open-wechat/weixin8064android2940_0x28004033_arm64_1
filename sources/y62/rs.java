package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class rs extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431645d;

    /* renamed from: e */
    public final /* synthetic */ ys f431646e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(ys ysVar, Continuation continuation) {
        super(2, continuation);
        this.f431646e = ysVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rs(this.f431646e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((rs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431645d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ys ysVar = this.f431646e;
            kotlinx.coroutines.flow.h2 h2Var = ((h62.n) ysVar.business(h62.n.class)).f259285h;
            qs qsVar = new qs(ysVar);
            this.f431645d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, qsVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
