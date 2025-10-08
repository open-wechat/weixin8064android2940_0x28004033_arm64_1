package com.tencent.mm.plugin.finder.extension.reddot;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f100115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f100116e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f100117f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(StringBuilder sb6, kotlin.jvm.internal.c0 c0Var, v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f100115d = sb6;
        this.f100116e = c0Var;
        this.f100117f = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f100115d, this.f100116e, this.f100117f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s2 s2Var = (s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f100115d.append("impl run on " + Thread.currentThread() + ';');
        this.f100116e.f292771d = this.f100117f.a();
        return oh5.f0.f319900a;
    }
}
