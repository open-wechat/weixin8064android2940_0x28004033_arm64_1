package com.tencent.mm.plugin.appbrand.ipc;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f73981d;

    /* renamed from: e */
    public final /* synthetic */ AccountScopedMainProcessTask f73982e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AccountScopedMainProcessTask accountScopedMainProcessTask, Continuation continuation) {
        super(2, continuation);
        this.f73982e = accountScopedMainProcessTask;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f73982e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f73981d;
        AccountScopedMainProcessTask accountScopedMainProcessTask = this.f73982e;
        try {
        } catch (nt0.c unused) {
            accountScopedMainProcessTask.A();
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f73981d = 1;
            if (AccountScopedMainProcessTask.y(accountScopedMainProcessTask, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                accountScopedMainProcessTask.B();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f73981d = 2;
        if (AccountScopedMainProcessTask.x(accountScopedMainProcessTask, this) == aVar) {
            return aVar;
        }
        accountScopedMainProcessTask.B();
        return oh5.f0.f319900a;
    }
}
