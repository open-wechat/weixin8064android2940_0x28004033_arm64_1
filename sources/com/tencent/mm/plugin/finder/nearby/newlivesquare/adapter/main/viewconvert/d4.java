package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f114704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f114705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(m82.h hVar, Continuation continuation, long j16) {
        super(2, continuation);
        this.f114704d = hVar;
        this.f114705e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f114704d, continuation, this.f114705e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d4 d4Var = (d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RecentWatchListConvert", "requestDelete fail feedId: " + this.f114705e + " error: " + ((m82.a) ((m82.b) this.f114704d).f303333b), null);
        return oh5.f0.f319900a;
    }
}
