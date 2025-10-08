package com.tencent.mm.plugin.brandservice.ui.timeline;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f88724d;

    /* renamed from: e */
    public final /* synthetic */ BizTimeLineSettingUI f88725e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(BizTimeLineSettingUI bizTimeLineSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f88725e = bizTimeLineSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h4(this.f88725e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f88724d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = this.f88725e.f88671n;
            this.f88724d = 1;
            if (((kotlinx.coroutines.b3) q2Var).S(this) == aVar) {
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
