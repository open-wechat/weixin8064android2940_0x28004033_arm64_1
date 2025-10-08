package com.tencent.mm.plugin.finder.assist;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f96639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f96640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f96641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(f2 f2Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f96640e = f2Var;
        this.f96641f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f96640e, this.f96641f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f96639d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f96640e.f96669a;
            this.f96639d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f96641f.invoke();
        return oh5.f0.f319900a;
    }
}
