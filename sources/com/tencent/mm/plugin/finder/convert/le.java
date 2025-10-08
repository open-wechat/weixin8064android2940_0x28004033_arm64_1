package com.tencent.mm.plugin.finder.convert;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class le extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe f98266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f98267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(xe xeVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f98266d = xeVar;
        this.f98267e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new le(this.f98266d, this.f98267e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((le) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = this.f98266d.V;
        StringBuilder sb6 = new StringBuilder("deleteLiveFeed FinderFeedLogic deleteFeed ");
        long j16 = this.f98267e;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        dl2.t.f214868a.b(j16);
        return Boolean.TRUE;
    }
}
