package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wp1;

/* loaded from: classes3.dex */
public final class ys extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f109167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f109167d = hVar;
        this.f109168e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ys(this.f109167d, continuation, this.f109168e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ys ysVar = (ys) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ysVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f109168e.f292782d = ((wp1) ((m82.i) this.f109167d).f303345b).f413601d;
        return oh5.f0.f319900a;
    }
}
