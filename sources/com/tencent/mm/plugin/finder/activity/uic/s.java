package com.tencent.mm.plugin.finder.activity.uic;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import vi2.p4;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f96456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96457e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(FinderActivityParticipateUIC finderActivityParticipateUIC, Continuation continuation) {
        super(2, continuation);
        this.f96457e = finderActivityParticipateUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f96457e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f96456d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f96456d = 1;
            objQ0 = bVar.Q0(13, this);
            if (objQ0 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objQ0 = ((Result) obj).getValue();
        }
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(objQ0);
        FinderActivityParticipateUIC finderActivityParticipateUIC = this.f96457e;
        if (zM318isSuccessimpl) {
            ic2 ic2Var = (ic2) objQ0;
            finderActivityParticipateUIC.getClass();
            p4 p4Var = finderActivityParticipateUIC.f96333s;
            if (p4Var != null) {
                p4Var.B3(0, 0, null, ic2Var);
            }
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objQ0);
        if (thM314exceptionOrNullimpl != null) {
            ch0.j jVar = thM314exceptionOrNullimpl instanceof ch0.j ? (ch0.j) thM314exceptionOrNullimpl : null;
            if (jVar != null) {
                finderActivityParticipateUIC.getClass();
                p4 p4Var2 = finderActivityParticipateUIC.f96333s;
                if (p4Var2 != null) {
                    p4Var2.onSceneEnd(jVar.f23797e, jVar.f23798f, null, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
