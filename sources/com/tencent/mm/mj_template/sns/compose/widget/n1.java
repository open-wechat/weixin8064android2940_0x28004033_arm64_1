package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f66004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f66005e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(androidx.paging.compose.e eVar, j1.u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f66004d = eVar;
        this.f66005e = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f66004d, this.f66005e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        androidx.paging.compose.e eVar = this.f66004d;
        boolean z16 = eVar.d().f441395a instanceof z4.v0;
        j1.u2 u2Var = this.f66005e;
        if (z16) {
            u2Var.setValue(new m1(eVar));
        } else {
            u2Var.setValue(null);
        }
        return oh5.f0.f319900a;
    }
}
