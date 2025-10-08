package com.tencent.mm.plugin.appbrand.launching;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ w0 f80310d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(w0 w0Var, Continuation continuation) {
        super(2, continuation);
        this.f80310d = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f80310d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r0 r0Var = r0.f80217a;
        w0 w0Var = this.f80310d;
        r0Var.a(w0Var.f80401d);
        new x0(w0Var.f80401d, w0Var.f80402e, w0Var.f80403f, w0Var.f80404g, w0Var.f80405h).run();
        return oh5.f0.f319900a;
    }
}
