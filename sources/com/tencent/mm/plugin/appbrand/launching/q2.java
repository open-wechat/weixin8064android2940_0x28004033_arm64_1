package com.tencent.mm.plugin.appbrand.launching;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f80174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f80175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(r2 r2Var, Continuation continuation) {
        super(2, continuation);
        this.f80175e = r2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f80175e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f80174d;
        r2 r2Var = this.f80175e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f80174d = 1;
                if (r2.d(r2Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLaunchFileCleanBlockingRunner", "transfer for appId:" + r2Var.f80223a + ", completed", null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppLaunchFileCleanBlockingRunner", "transfer for appId:" + r2Var.f80223a + ", get exception:" + th6, null);
        }
        return oh5.f0.f319900a;
    }
}
