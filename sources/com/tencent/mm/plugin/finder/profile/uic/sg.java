package com.tencent.mm.plugin.finder.profile.uic;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sg extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.emoticon.s f117326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117327e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg(com.tencent.wechat.aff.emoticon.s sVar, FinderProfileTabUIC finderProfileTabUIC, Continuation continuation) {
        super(2, continuation);
        this.f117326d = sVar;
        this.f117327e = finderProfileTabUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sg(this.f117326d, this.f117327e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        sg sgVar = (sg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sgVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.wechat.aff.emoticon.s sVar = this.f117326d;
        boolean z16 = sVar.f202731c.isEmpty() && sVar.f202732d.isEmpty();
        FinderProfileTabUIC finderProfileTabUIC = this.f117327e;
        if (z16) {
            finderProfileTabUIC.getClass();
            ah0.v.V(new nh(finderProfileTabUIC));
        } else {
            finderProfileTabUIC.getClass();
            ah0.v.V(new eg(finderProfileTabUIC));
        }
        return oh5.f0.f319900a;
    }
}
