package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.zv1;

/* loaded from: classes.dex */
public final class rr extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f113077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs f113078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr(m82.h hVar, Continuation continuation, zs zsVar, kotlin.jvm.internal.c0 c0Var) {
        super(2, continuation);
        this.f113077d = hVar;
        this.f113078e = zsVar;
        this.f113079f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rr(this.f113077d, continuation, this.f113078e, this.f113079f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        rr rrVar = (rr) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rrVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        zv1 zv1Var = (zv1) ((m82.i) this.f113077d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f113078e.f113832J, "[cgiDelLottery] success, resp = " + ah0.b0.g(zv1Var), null);
        this.f113079f.f292771d = true;
        return oh5.f0.f319900a;
    }
}
