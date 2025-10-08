package com.tencent.mm.plugin.finder.ui;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ic2;

/* loaded from: classes9.dex */
public final class p9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f121915d;

    /* renamed from: e */
    public int f121916e;

    /* renamed from: f */
    public final /* synthetic */ FinderModifyNameUI f121917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(FinderModifyNameUI finderModifyNameUI, Continuation continuation) {
        super(2, continuation);
        this.f121917f = finderModifyNameUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p9(this.f121917f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f121916e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f121916e = 1;
            objQ0 = bVar.Q0(2, this);
            if (objQ0 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objQ0 = ((Result) obj).getValue();
        }
        if (Result.m318isSuccessimpl(objQ0)) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            o9 o9Var = new o9((ic2) objQ0, this.f121917f, null);
            this.f121915d = objQ0;
            this.f121916e = 2;
            if (kotlinx.coroutines.l.g(f3Var, o9Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
