package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j1.u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f65868d = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f65868d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j1.u2 u2Var = this.f65868d;
        ((Number) u2Var.getValue()).intValue();
        if (((Number) u2Var.getValue()).intValue() == 0) {
            u2Var.setValue(new Integer(Integer.MAX_VALUE));
        }
        return oh5.f0.f319900a;
    }
}
