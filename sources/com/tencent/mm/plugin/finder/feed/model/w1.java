package com.tencent.mm.plugin.finder.feed.model;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f102539d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f102540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f102541f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f102542g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y1 f102543h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pj0.r f102544i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102545m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f102546n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader, Object obj, y1 y1Var, pj0.r rVar, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f102541f = finderFeedShareRelativeListLoader;
        this.f102542g = obj;
        this.f102543h = y1Var;
        this.f102544i = rVar;
        this.f102545m = n0Var;
        this.f102546n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w1 w1Var = new w1(this.f102541f, this.f102542g, this.f102543h, this.f102544i, this.f102545m, this.f102546n, continuation);
        w1Var.f102540e = obj;
        return w1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f102539d;
        pj0.r rVar = this.f102544i;
        y1 y1Var = this.f102543h;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f102540e;
                di5.l lVar = this.f102541f.E;
                Object obj2 = this.f102542g;
                if (lVar != null) {
                    lVar.invoke(new Integer(((g32.n0) obj2).f235580y));
                }
                com.tencent.mm.sdk.platformtools.m2.j(y1Var.getTAG(), "start request", null);
                v1 v1Var = new v1(obj2, y1Var);
                th5.l f7257e = x0Var.getF7257e();
                int i17 = kotlinx.coroutines.q2.K0;
                bj2.c cVar = new bj2.c(v1Var, (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d), null, 4, null);
                this.f102539d = 1;
                objJ = iq1.l.j(cVar, false, this, 1, null);
                if (objJ == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    rVar.b(pj0.u.f327774f);
                    return oh5.f0.f319900a;
                }
                ResultKt.throwOnFailure(obj);
                objJ = obj;
            }
            com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) objJ;
            th5.l f7257e2 = y1Var.getMainScope().getF7257e();
            u1 u1Var = new u1(this.f102543h, fVar, this.f102542g, this.f102545m, this.f102546n, this.f102541f, null);
            this.f102539d = 2;
            if (kotlinx.coroutines.l.g(f7257e2, u1Var, this) == aVar) {
                return aVar;
            }
            rVar.b(pj0.u.f327774f);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            rVar.b(pj0.u.f327774f);
            throw th6;
        }
    }
}
