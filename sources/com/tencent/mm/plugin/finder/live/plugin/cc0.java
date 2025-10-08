package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;

/* loaded from: classes.dex */
public final class cc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f106220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc0(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f106220d = hVar;
        this.f106221e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cc0(this.f106220d, continuation, this.f106221e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        cc0 cc0Var = (cc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cc0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f106221e.f292782d = (a21) ((m82.i) this.f106220d).f303345b;
        return oh5.f0.f319900a;
    }
}
