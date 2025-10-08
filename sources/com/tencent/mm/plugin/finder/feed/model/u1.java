package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f102503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f102504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f102505f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102506g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f102507h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f102508i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(y1 y1Var, com.tencent.mm.modelbase.f fVar, Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, long j16, FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader, Continuation continuation) {
        super(2, continuation);
        this.f102503d = y1Var;
        this.f102504e = fVar;
        this.f102505f = obj;
        this.f102506g = n0Var;
        this.f102507h = j16;
        this.f102508i = finderFeedShareRelativeListLoader;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f102503d, this.f102504e, this.f102505f, this.f102506g, this.f102507h, this.f102508i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y1 y1Var = this.f102503d;
        com.tencent.mm.modelbase.f fVar = this.f102504e;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        Object obj2 = this.f102505f;
        IResponse iResponseDealOnSceneEnd = y1Var.dealOnSceneEnd(i16, i17, str, (com.tencent.mm.modelbase.i) obj2, fVar.f66523d);
        if (iResponseDealOnSceneEnd != null) {
            this.f102506g.onFetchDone(iResponseDealOnSceneEnd);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f102507h;
        boolean z16 = fVar.f66520a == 0 && fVar.f66521b == 0;
        di5.q qVar = this.f102508i.F;
        if (qVar == null) {
            return null;
        }
        qVar.invoke(new Integer(((g32.n0) obj2).f235580y), new Integer((int) jCurrentTimeMillis), Boolean.valueOf(z16));
        return oh5.f0.f319900a;
    }
}
