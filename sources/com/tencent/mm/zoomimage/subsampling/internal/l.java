package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f201604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f201605e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f201605e = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f201605e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f201604d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m0 m0Var = this.f201605e;
            e3 e3Var = ((ya5.b) m0Var.f201617c).f433471a.f433474a.f14122p;
            k kVar = new k(m0Var);
            this.f201604d = 1;
            if (((g3) e3Var).a(kVar, this) == aVar) {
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
