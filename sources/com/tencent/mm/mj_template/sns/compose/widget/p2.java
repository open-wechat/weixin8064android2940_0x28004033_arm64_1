package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f66060d;

    /* renamed from: e */
    public final /* synthetic */ s2 f66061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(s2 s2Var, Continuation continuation) {
        super(2, continuation);
        this.f66061e = s2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f66061e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66060d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s2 s2Var = this.f66061e;
            rs0.h hVar = s2Var.f66127r;
            if (hVar != null) {
                if (!s2Var.f66128s) {
                    s2Var.f66118f.invoke(Boolean.FALSE, Boolean.TRUE);
                }
                this.f66060d = 1;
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
        return oh5.f0.f319900a;
    }
}
