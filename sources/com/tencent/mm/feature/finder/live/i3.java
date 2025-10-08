package com.tencent.mm.feature.finder.live;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f62900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vh0.g f62901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f62902f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f62903g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ jp1 f62904h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(vh0.g gVar, long j16, String str, jp1 jp1Var, Continuation continuation) {
        super(2, continuation);
        this.f62901e = gVar;
        this.f62902f = j16;
        this.f62903g = str;
        this.f62904h = jp1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f62901e, this.f62902f, this.f62903g, this.f62904h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f62900d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "enterPreloadPlayer: preload start", null);
            tc2.e eVar = new tc2.e(this.f62901e, this.f62902f, this.f62903g, this.f62904h, null, 16, null);
            this.f62900d = 1;
            if (eVar.m(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = bc.n.f14143g0;
        bc.m.f14142a = null;
        return oh5.f0.f319900a;
    }
}
