package com.tencent.mm.storage;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pa5;

/* loaded from: classes12.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f183416d;

    /* renamed from: e, reason: collision with root package name */
    public int f183417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f183418f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(y yVar, Continuation continuation) {
        super(2, continuation);
        this.f183418f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f183418f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        j0 j0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f183417e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j0 j0Var2 = j0.f183492a;
            this.f183416d = j0Var2;
            this.f183417e = 1;
            Object objE = j0.e(j0Var2, true, this.f183418f, this);
            if (objE == aVar) {
                return aVar;
            }
            j0Var = j0Var2;
            obj = objE;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j0Var = (j0) this.f183416d;
            ResultKt.throwOnFailure(obj);
        }
        j0Var.getClass();
        j0.f183500i = (pa5) obj;
        return oh5.f0.f319900a;
    }
}
