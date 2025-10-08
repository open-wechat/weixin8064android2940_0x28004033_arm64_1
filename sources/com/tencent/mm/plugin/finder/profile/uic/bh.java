package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bh extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(FinderProfileTabUIC finderProfileTabUIC, Continuation continuation) {
        super(2, continuation);
        this.f116642d = finderProfileTabUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bh(this.f116642d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bh bhVar = (bh) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        bhVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderTabUIC.d4(this.f116642d, 10, 0, 2, null);
        return oh5.f0.f319900a;
    }
}
