package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qp2.f f107779e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(m82.h hVar, Continuation continuation, qp2.f fVar) {
        super(2, continuation);
        this.f107778d = hVar;
        this.f107779e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f107778d, continuation, this.f107779e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p2 p2Var = (p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f107778d).f303333b;
        this.f107779e.b();
        com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "get live info failed " + aVar2.f303331a, null);
        return oh5.f0.f319900a;
    }
}
