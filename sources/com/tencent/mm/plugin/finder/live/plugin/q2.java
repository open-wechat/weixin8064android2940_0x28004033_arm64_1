package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qp2.f f107917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f107918f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f107919g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(m82.h hVar, Continuation continuation, qp2.f fVar, l3 l3Var, di5.a aVar) {
        super(2, continuation);
        this.f107916d = hVar;
        this.f107917e = fVar;
        this.f107918f = l3Var;
        this.f107919g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f107916d, continuation, this.f107917e, this.f107918f, this.f107919g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q2 q2Var = (q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a21 a21Var = (a21) ((m82.i) this.f107916d).f303345b;
        this.f107917e.b();
        jp1 jp1Var = (jp1) a21Var.getCustom(1);
        if (jp1Var != null) {
            l3 l3Var = this.f107918f;
            l3Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "updateLiveInfo replayStatus\uff1a" + jp1Var.getInteger(31), null);
            xd2.b bVar = l3Var.S;
            if (bVar != null) {
                bVar.f422629t = jp1Var;
                l3Var.D1(bVar);
            }
            this.f107919g.invoke();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "get live info success, but liveInfo is null", null);
        }
        return oh5.f0.f319900a;
    }
}
