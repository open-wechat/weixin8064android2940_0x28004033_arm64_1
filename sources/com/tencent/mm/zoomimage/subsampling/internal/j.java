package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f201590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f201591e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f201591e = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f201591e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f201590d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m0 m0Var = this.f201591e;
            kotlinx.coroutines.flow.j jVarG = kotlinx.coroutines.flow.l.g(((ya5.b) m0Var.f201617c).f433471a.f433474a.f14121o, 80L);
            i iVar = new i(m0Var);
            this.f201590d = 1;
            if (jVarG.a(iVar, this) == aVar) {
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
