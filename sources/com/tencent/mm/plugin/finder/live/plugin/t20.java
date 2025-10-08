package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class t20 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d30 f108349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.d0 f108350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t20(d30 d30Var, qd2.d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f108349e = d30Var;
        this.f108350f = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t20(this.f108349e, this.f108350f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t20) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108348d;
        d30 d30Var = this.f108349e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = d30Var.f106330w;
            this.f108348d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        sf2.j5 j5Var = ((zd2.c6) d30Var.f106315e.a(zd2.c6.class)).f443668w;
        qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        if (tVar != null) {
            long j17 = tVar.f335623d;
            qd2.d0 d0Var = this.f108350f;
            if (j17 == d0Var.f335623d && kotlin.jvm.internal.o.b(tVar.f335634r, d0Var.f335634r)) {
                qb2.nc ncVar = qb2.nc.f334681a;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
                if (k0Var != null) {
                    aj0.b bVar = aj0.b.H2;
                    Bundle bundle = new Bundle();
                    qx1 qx1Var = new qx1();
                    qx1Var.set(0, 13);
                    qx1Var.set(2, new com.tencent.mm.protobuf.g(d0Var.f335573v.toByteArray()));
                    qx1Var.set(4, Long.valueOf(d0Var.f335623d));
                    qx1Var.set(13, d0Var.f335634r);
                    bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
                    k0Var.statusChange(bVar, bundle);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
