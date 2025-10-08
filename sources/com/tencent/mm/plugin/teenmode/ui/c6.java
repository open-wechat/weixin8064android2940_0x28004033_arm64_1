package com.tencent.mm.plugin.teenmode.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f163055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f163056e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163057f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(kotlinx.coroutines.flow.j jVar, TeenModePrivatePwdUI teenModePrivatePwdUI, Continuation continuation) {
        super(2, continuation);
        this.f163056e = jVar;
        this.f163057f = teenModePrivatePwdUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c6(this.f163056e, this.f163057f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f163055d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b6 b6Var = new b6(this.f163057f);
            this.f163055d = 1;
            if (this.f163056e.a(b6Var, this) == aVar) {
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
