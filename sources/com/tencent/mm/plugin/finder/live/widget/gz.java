package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mj6;

/* loaded from: classes.dex */
public final class gz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFinderDetailWidget f111939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mj6 f111940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f111941f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f111942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz(FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, mj6 mj6Var, di5.l lVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f111939d = finderLiveVisitorFinderDetailWidget;
        this.f111940e = mj6Var;
        this.f111941f = lVar;
        this.f111942g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gz(this.f111939d, this.f111940e, this.f111941f, this.f111942g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        gz gzVar = (gz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gzVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderLiveVisitorFinderDetailWidget.a(this.f111939d, this.f111940e, this.f111941f, this.f111942g);
        return oh5.f0.f319900a;
    }
}
