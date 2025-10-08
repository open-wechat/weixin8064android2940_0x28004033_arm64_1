package c72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20053d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f20054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f20054e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f20054e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20053d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x xVar = this.f20054e;
            kotlinx.coroutines.flow.h2 h2Var = ((h62.g) xVar.business(h62.g.class)).f259265o;
            f fVar = new f(xVar);
            this.f20053d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, fVar, this) == aVar) {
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
