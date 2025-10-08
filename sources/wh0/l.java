package wh0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f391962d;

    /* renamed from: e */
    public int f391963e;

    /* renamed from: f */
    public final /* synthetic */ p f391964f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f391964f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f391964f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391963e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p pVar = this.f391964f;
            this.f391962d = pVar;
            this.f391963e = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            u0 u0Var = t0.f344539d;
            k kVar = new k(pVar, rVar);
            pVar.getClass();
            ((t0) u0Var).h(kVar, "MMXp2pWrapper-THREAD-POOL-TAG");
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
