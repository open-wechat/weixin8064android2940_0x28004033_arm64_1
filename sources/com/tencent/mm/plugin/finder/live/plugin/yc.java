package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109121d;

    public yc(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yc(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new yc((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109121d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f109121d = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            long jCurrentTimeMillis = System.currentTimeMillis();
            fd fdVar = new fd(jCurrentTimeMillis, nVar);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "[WeCoin] getWeCoinBalance: requestId:" + jCurrentTimeMillis, null);
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).b(new qb2.v3(jCurrentTimeMillis, fdVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
