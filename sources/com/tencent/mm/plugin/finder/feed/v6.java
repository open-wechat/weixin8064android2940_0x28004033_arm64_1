package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f105020e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(b7 b7Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f105019d = b7Var;
        this.f105020e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v6(this.f105019d, this.f105020e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return new Integer(this.f105019d.f100476g.e(this.f105020e));
    }
}
