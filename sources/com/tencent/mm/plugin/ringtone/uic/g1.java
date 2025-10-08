package com.tencent.mm.plugin.ringtone.uic;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yq4.l0 f149077e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f149078f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(yq4.l0 l0Var, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f149077e = l0Var;
        this.f149078f = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f149077e, this.f149078f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149076d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tl3.s sVar = tl3.u.f365573f;
            yq4.l0 l0Var = this.f149077e;
            int i17 = l0Var.f438771e;
            int i18 = l0Var.f438772f;
            this.f149076d = 1;
            obj = sVar.d(1, 1, l0Var, i17, i18, 0, "", this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean z16 = ((ch0.i) obj).f23794a;
        Continuation continuation = this.f149078f;
        if (z16) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return oh5.f0.f319900a;
    }
}
