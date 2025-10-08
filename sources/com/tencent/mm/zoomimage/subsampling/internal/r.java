package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes12.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f201695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f201696e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f201696e = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f201696e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f201695d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m0 m0Var = this.f201696e;
            h2 h2Var = m0Var.f201625k;
            q qVar = new q(m0Var);
            this.f201695d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, qVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
