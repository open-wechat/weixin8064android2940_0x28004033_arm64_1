package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ij extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f126674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl f126675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij(fl flVar, Continuation continuation) {
        super(2, continuation);
        this.f126675e = flVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ij(this.f126675e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ij) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126674d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f126674d = 1;
            objQ0 = bVar.Q0(3, this);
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
        Result.m314exceptionOrNullimpl(objQ0);
        this.f126675e.f126373p = false;
        return oh5.f0.f319900a;
    }
}
