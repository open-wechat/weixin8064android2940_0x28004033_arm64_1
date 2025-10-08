package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class vs extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432018d;

    /* renamed from: e */
    public final /* synthetic */ ys f432019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs(ys ysVar, Continuation continuation) {
        super(2, continuation);
        this.f432019e = ysVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vs(this.f432019e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((vs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432018d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ys ysVar = this.f432019e;
            kotlinx.coroutines.flow.h2 h2Var = ((h62.n) ysVar.business(h62.n.class)).f259287m;
            us usVar = new us(ysVar);
            this.f432018d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, usVar, this) == aVar) {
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
