package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xs extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f109049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bu f109050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs(m82.h hVar, Continuation continuation, bu buVar) {
        super(2, continuation);
        this.f109049d = hVar;
        this.f109050e = buVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xs(this.f109049d, continuation, this.f109050e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xs xsVar = (xs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xsVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f109049d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.e(this.f109050e.f106153r, "fetch singer failed " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
