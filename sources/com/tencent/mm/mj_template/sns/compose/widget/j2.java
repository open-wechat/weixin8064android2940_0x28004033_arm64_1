package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f65897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f65898e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(y1.d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f65898e = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j2 j2Var = new j2(this.f65898e, continuation);
        j2Var.f65897d = obj;
        return j2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((kotlinx.coroutines.b3) kotlinx.coroutines.u2.h(((kotlinx.coroutines.x0) this.f65897d).getF7257e())).N(new i2(this.f65898e));
        return oh5.f0.f319900a;
    }
}
