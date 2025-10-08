package com.tencent.mm.plugin.appbrand.report.quality;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f83276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f83277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f83277e = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f83277e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83276d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f83276d = 1;
            if (((b3) this.f83277e).S(this) == aVar) {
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
