package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes12.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f201644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f201645e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f201645e = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f201645e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f201644d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m0 m0Var = this.f201645e;
            e3 e3Var = ((ya5.b) m0Var.f201617c).f433471a.f433474a.Q;
            m mVar = new m(m0Var);
            this.f201644d = 1;
            if (((g3) e3Var).a(mVar, this) == aVar) {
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
