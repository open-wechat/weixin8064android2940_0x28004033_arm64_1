package com.tencent.mm.plugin.finder.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderConversationFragment f122136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(FinderConversationFragment finderConversationFragment, Continuation continuation) {
        super(2, continuation);
        this.f122136d = finderConversationFragment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u2(this.f122136d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u2 u2Var = (u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = FinderConversationFragment.I;
        this.f122136d.b0().notifyItemChanged(0);
        return oh5.f0.f319900a;
    }
}
