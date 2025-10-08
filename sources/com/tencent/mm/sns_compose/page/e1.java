package com.tencent.mm.sns_compose.page;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ iu4.t f182972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iu4.t f182973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(iu4.t tVar, iu4.t tVar2, Continuation continuation) {
        super(2, continuation);
        this.f182972d = tVar;
        this.f182973e = tVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f182972d, this.f182973e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e1 e1Var = (e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        lp1.f fVar = lp1.g.f299044a;
        iu4.t tVar = this.f182972d;
        String str = tVar.f272583d;
        jp1.u uVar = jp1.u.f281700h;
        fVar.j("MomentsTogetherHistoryBrowsing", "withFriendFeedCount", str, uVar);
        if ((tVar.f272590k & 32) > 0) {
            fVar.j("MomentsTogetherHistoryBrowsing", "withFriendExtraFeedCount", tVar.f272583d, uVar);
        }
        String snsId = this.f182973e.f272583d;
        kotlin.jvm.internal.o.g(snsId, "snsId");
        fVar.m("MomentsTogetherHistoryBrowsing", "withFriendDetailAction", ah0.v.t(0L), "0,0,0,0,0", jp1.u.f281696d);
        return oh5.f0.f319900a;
    }
}
