package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFinderDetailWidget f112242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f112243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f112242d = finderLiveVisitorFinderDetailWidget;
        this.f112243e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jz(this.f112242d, this.f112243e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jz jzVar = (jz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jzVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f112242d.setVisibility(8);
        this.f112243e.invoke();
        return oh5.f0.f319900a;
    }
}
