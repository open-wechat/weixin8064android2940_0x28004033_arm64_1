package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f257673d;

    /* renamed from: e */
    public final /* synthetic */ y0.n f257674e;

    /* renamed from: f */
    public final /* synthetic */ t1.i0 f257675f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y0.n nVar, t1.i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f257674e = nVar;
        this.f257675f = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f257674e, this.f257675f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f257673d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.h2 h2Var = ((y0.p) this.f257674e).f428560a;
            r rVar = new r(this.f257675f);
            this.f257673d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, rVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
