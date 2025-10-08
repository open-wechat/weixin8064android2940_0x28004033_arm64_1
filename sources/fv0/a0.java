package fv0;

import bv4.n0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f233758d;

    public a0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new a0((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f233758d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = n0.c(b0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            this.f233758d = 1;
            if (b0.Ca((b0) mVarC, this) == aVar) {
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
