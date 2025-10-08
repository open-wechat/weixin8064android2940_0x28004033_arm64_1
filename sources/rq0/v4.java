package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f348416d;

    /* renamed from: e, reason: collision with root package name */
    public int f348417e;

    public v4(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v4(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new v4((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348417e;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bv4.m mVar = (bv4.m) this.f348416d;
            ResultKt.throwOnFailure(obj);
            return mVar;
        }
        ResultKt.throwOnFailure(obj);
        bv4.m mVarC = bv4.n0.c(zj0.q0.class);
        zj0.q0 q0Var = (zj0.q0) mVarC;
        kotlin.jvm.internal.o.d(q0Var);
        zj0.q0.V6(q0Var, false, 1, null);
        this.f348416d = mVarC;
        this.f348417e = 1;
        Object objG = ls0.g5.f299614a.g(this);
        if (objG != aVar) {
            objG = oh5.f0.f319900a;
        }
        return objG == aVar ? aVar : mVarC;
    }
}
