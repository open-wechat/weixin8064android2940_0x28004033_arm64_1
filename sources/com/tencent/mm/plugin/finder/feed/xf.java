package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xf extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f105214d;

    /* renamed from: e */
    public final /* synthetic */ bg f105215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf(m82.h hVar, Continuation continuation, bg bgVar) {
        super(2, continuation);
        this.f105214d = hVar;
        this.f105215e = bgVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xf(this.f105214d, continuation, this.f105215e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xf xfVar = (xf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f105214d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f105215e.f100522d, "tryFetchAutoSwipeInfo " + aVar2.f303331a, null);
        return oh5.f0.f319900a;
    }
}
