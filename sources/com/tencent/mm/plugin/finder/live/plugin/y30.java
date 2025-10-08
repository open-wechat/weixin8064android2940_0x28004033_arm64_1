package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx1;

/* loaded from: classes.dex */
public final class y30 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.t f109081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v40 f109082f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.t f109083g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y30(qd2.t tVar, v40 v40Var, qd2.t tVar2, Continuation continuation) {
        super(2, continuation);
        this.f109081e = tVar;
        this.f109082f = v40Var;
        this.f109083g = tVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y30(this.f109081e, this.f109082f, this.f109083g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y30) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109080d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f109081e.f335628i * 1000;
            this.f109080d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        v40 v40Var = this.f109082f;
        sf2.j5 j5Var = ((zd2.c6) v40Var.P0(zd2.c6.class)).f443668w;
        qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        long j17 = tVar != null ? tVar.f335623d : 0L;
        String str = v40Var.f108630s;
        StringBuilder sb6 = new StringBuilder("[checkAndLaunchDelayDismissJob] after dalay curPromoteDataId = ");
        sb6.append(j17);
        sb6.append(" , remotePromoteDataId = ");
        qd2.t tVar2 = this.f109083g;
        sb6.append(tVar2.f335623d);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (j17 == tVar2.f335623d) {
            qb2.nc ncVar = qb2.nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            if (k0Var != null) {
                aj0.b bVar = aj0.b.H2;
                Bundle bundle = new Bundle();
                qx1 qx1Var = new qx1();
                qx1Var.set(0, Integer.valueOf(tVar2.f335630n));
                com.tencent.mm.protobuf.g gVar = tVar2.f335629m;
                if (gVar != null) {
                    byte[] bArrG = gVar.g();
                    qx1Var.set(2, new com.tencent.mm.protobuf.g(bArrG, 0, bArrG.length));
                }
                qx1Var.set(4, Long.valueOf(tVar2.f335623d));
                bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
                k0Var.statusChange(bVar, bundle);
            }
        }
        return oh5.f0.f319900a;
    }
}
