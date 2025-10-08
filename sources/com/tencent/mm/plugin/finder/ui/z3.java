package com.tencent.mm.plugin.finder.ui;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f122305d;

    public z3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new z3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f122305d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f122305d = 1;
            if (bVar.Q0(15, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
        }
        return oh5.f0.f319900a;
    }
}
