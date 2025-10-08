package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f111005d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f111006e;

    /* renamed from: f */
    public final /* synthetic */ o9 f111007f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(m82.h hVar, Continuation continuation, kotlin.jvm.internal.c0 c0Var, o9 o9Var) {
        super(2, continuation);
        this.f111005d = hVar;
        this.f111006e = c0Var;
        this.f111007f = o9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v8(this.f111005d, continuation, this.f111006e, this.f111007f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v8 v8Var = (v8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f111006e.f292771d = true;
        o9 o9Var = this.f111007f;
        o9Var.f110858s = o9Var.A;
        ah0.v.V(new z8(o9Var));
        return oh5.f0.f319900a;
    }
}
