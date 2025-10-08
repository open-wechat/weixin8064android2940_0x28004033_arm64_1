package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a00 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f105900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i00 f105901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.y f105902f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(i00 i00Var, qd2.y yVar, Continuation continuation) {
        super(2, continuation);
        this.f105901e = i00Var;
        this.f105902f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a00 a00Var = new a00(this.f105901e, this.f105902f, continuation);
        a00Var.f105900d = obj;
        return a00Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a00 a00Var = (a00) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a00Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f105900d;
        i00 i00Var = this.f105901e;
        kotlinx.coroutines.q2 q2Var = i00Var.f106937q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        i00Var.f106937q = kotlinx.coroutines.l.d(x0Var, null, null, new zz(i00Var, this.f105902f, null), 3, null);
        return oh5.f0.f319900a;
    }
}
