package js0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283577d;

    public k0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new k0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283577d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.n0 n0Var = (zj0.n0) bv4.n0.c(zj0.n0.class);
            this.f283577d = 1;
            ((q7) n0Var).getClass();
            obj = ls0.l2.f299782a.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
