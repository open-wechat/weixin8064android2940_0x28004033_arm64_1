package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f105259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f105260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f105261f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tn2.n f105262g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(int i16, b7 b7Var, long j16, tn2.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f105259d = i16;
        this.f105260e = b7Var;
        this.f105261f = j16;
        this.f105262g = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y6(this.f105259d, this.f105260e, this.f105261f, this.f105262g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y6 y6Var = (y6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b7 b7Var = this.f105260e;
        int i16 = this.f105259d;
        if (i16 == -1) {
            b7Var.u0(this.f105261f);
        } else {
            b7Var.w0(i16);
        }
        tn2.n nVar = this.f105262g;
        nVar.A(false);
        nVar.t();
        return oh5.f0.f319900a;
    }
}
