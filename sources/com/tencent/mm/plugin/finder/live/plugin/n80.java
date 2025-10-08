package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n80 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q80 f107534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n80(q80 q80Var, Continuation continuation) {
        super(2, continuation);
        this.f107534d = q80Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n80(this.f107534d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n80 n80Var = (n80) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n80Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubtitlePlugin", "count down timeout, hideSubtitle", null);
        q80.s1(this.f107534d);
        return oh5.f0.f319900a;
    }
}
