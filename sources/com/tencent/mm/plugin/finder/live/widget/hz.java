package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mj6;

/* loaded from: classes.dex */
public final class hz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFinderDetailWidget f112021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f112022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f112023f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f112024g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz(FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, Object obj, di5.l lVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f112021d = finderLiveVisitorFinderDetailWidget;
        this.f112022e = obj;
        this.f112023f = lVar;
        this.f112024g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hz(this.f112021d, this.f112022e, this.f112023f, this.f112024g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        hz hzVar = (hz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hzVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Object ret = this.f112022e;
        kotlin.jvm.internal.o.f(ret, "$ret");
        di5.l lVar = this.f112023f;
        di5.a aVar2 = this.f112024g;
        FinderLiveVisitorFinderDetailWidget.a(this.f112021d, (mj6) ret, lVar, aVar2);
        return oh5.f0.f319900a;
    }
}
