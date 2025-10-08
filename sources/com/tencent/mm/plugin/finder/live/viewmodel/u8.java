package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f110990d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110991e;

    /* renamed from: f */
    public final /* synthetic */ o9 f110992f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(m82.h hVar, Continuation continuation, kotlin.jvm.internal.c0 c0Var, o9 o9Var) {
        super(2, continuation);
        this.f110990d = hVar;
        this.f110991e = c0Var;
        this.f110992f = o9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u8(this.f110990d, continuation, this.f110991e, this.f110992f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u8 u8Var = (u8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f110990d).f303333b;
        this.f110991e.f292771d = false;
        ah0.v.V(new b9(this.f110992f, aVar2));
        return oh5.f0.f319900a;
    }
}
