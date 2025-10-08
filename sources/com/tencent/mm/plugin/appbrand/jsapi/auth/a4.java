package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.is3;

/* loaded from: classes8.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f74941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c4 f74942e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ is3 f74943f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(c4 c4Var, is3 is3Var, Continuation continuation) {
        super(2, continuation);
        this.f74942e = c4Var;
        this.f74943f = is3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a4(this.f74942e, this.f74943f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f74941d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q3 q3Var = new q3(this.f74942e.f75074d, this.f74943f);
            this.f74941d = 1;
            if (q3Var.a(this) == aVar) {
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
