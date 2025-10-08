package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f66089d;

    /* renamed from: e */
    public final /* synthetic */ s2 f66090e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(s2 s2Var, Continuation continuation) {
        super(2, continuation);
        this.f66090e = s2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f66090e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66089d;
        s2 s2Var = this.f66090e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rs0.h hVar = s2Var.f66127r;
            if (hVar != null) {
                this.f66089d = 1;
                if (hVar.d(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s2Var.f66127r = null;
        return oh5.f0.f319900a;
    }
}
