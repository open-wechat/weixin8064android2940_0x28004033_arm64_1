package com.tencent.mm.plugin.brandservice.ui.timeline;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f88698d;

    /* renamed from: e */
    public final /* synthetic */ BizTimeLineSettingUI f88699e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(BizTimeLineSettingUI bizTimeLineSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f88699e = bizTimeLineSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f88699e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f88698d;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizTimeLineSettingUI", "e = " + e16.getMessage(), null);
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f88698d = 1;
            if (kotlinx.coroutines.j1.b(800L, this) == aVar) {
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
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        c4 c4Var = new c4(this.f88699e, null);
        this.f88698d = 2;
        if (kotlinx.coroutines.l.g(f3Var, c4Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
