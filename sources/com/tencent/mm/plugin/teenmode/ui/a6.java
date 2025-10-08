package com.tencent.mm.plugin.teenmode.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f163028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f163029e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163030f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f163031g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(kotlinx.coroutines.flow.j jVar, TeenModePrivatePwdUI teenModePrivatePwdUI, int i16, Continuation continuation) {
        super(2, continuation);
        this.f163029e = jVar;
        this.f163030f = teenModePrivatePwdUI;
        this.f163031g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a6(this.f163029e, this.f163030f, this.f163031g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f163028d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z5 z5Var = new z5(this.f163030f, this.f163031g);
            this.f163028d = 1;
            if (this.f163029e.a(z5Var, this) == aVar) {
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
