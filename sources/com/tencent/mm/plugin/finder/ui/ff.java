package com.tencent.mm.plugin.finder.ui;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ic2;

/* loaded from: classes9.dex */
public final class ff extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f121552d;

    /* renamed from: e, reason: collision with root package name */
    public int f121553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderSettingDetailInfoUI f121554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(FinderSettingDetailInfoUI finderSettingDetailInfoUI, Continuation continuation) {
        super(2, continuation);
        this.f121554f = finderSettingDetailInfoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ff(this.f121554f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ff) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f121553e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f121553e = 1;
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
            ef efVar = new ef(this.f121554f, (ic2) objQ0, null);
            this.f121552d = objQ0;
            this.f121553e = 2;
            if (kotlinx.coroutines.l.g(f3Var, efVar, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
