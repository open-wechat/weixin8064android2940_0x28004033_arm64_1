package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u20 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f108489d;

    /* renamed from: e */
    public final /* synthetic */ d30 f108490e;

    /* renamed from: f */
    public final /* synthetic */ qd2.d0 f108491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u20(d30 d30Var, qd2.d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f108490e = d30Var;
        this.f108491f = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u20 u20Var = new u20(this.f108490e, this.f108491f, continuation);
        u20Var.f108489d = obj;
        return u20Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u20 u20Var = (u20) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u20Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f108489d;
        d30 d30Var = this.f108490e;
        kotlinx.coroutines.q2 q2Var = d30Var.f106331x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        d30Var.f106331x = kotlinx.coroutines.l.d(x0Var, null, null, new t20(d30Var, this.f108491f, null), 3, null);
        return oh5.f0.f319900a;
    }
}
