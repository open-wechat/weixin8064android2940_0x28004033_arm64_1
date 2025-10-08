package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348350d;

    public t7(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new t7((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348350d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.q0 q0Var = (zj0.q0) bv4.n0.c(zj0.q0.class);
            this.f348350d = 1;
            ((js0.k8) q0Var).getClass();
            ls0.g5 g5Var = ls0.g5.f299614a;
            if (ls0.l2.f299782a.a(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zj0.q0 q0Var2 = (zj0.q0) bv4.n0.c(zj0.q0.class);
        this.f348350d = 2;
        ((js0.k8) q0Var2).getClass();
        Object objE = ls0.g5.f299614a.e(this);
        if (objE != aVar) {
            objE = f0Var;
        }
        return objE == aVar ? aVar : f0Var;
    }
}
