package com.tencent.mm.plugin.teenmode.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f163081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f163082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163083f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(kotlinx.coroutines.flow.j jVar, TeenModePrivatePwdUI teenModePrivatePwdUI, Continuation continuation) {
        super(2, continuation);
        this.f163082e = jVar;
        this.f163083f = teenModePrivatePwdUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e6(this.f163082e, this.f163083f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f163081d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d6 d6Var = new d6(this.f163083f);
            this.f163081d = 1;
            if (this.f163082e.a(d6Var, this) == aVar) {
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
