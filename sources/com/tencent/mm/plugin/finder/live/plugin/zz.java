package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class zz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i00 f109340e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.y f109341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz(i00 i00Var, qd2.y yVar, Continuation continuation) {
        super(2, continuation);
        this.f109340e = i00Var;
        this.f109341f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zz(this.f109340e, this.f109341f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109339d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f109340e.f106936p;
            this.f109339d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(0, 1);
            qd2.y yVar = this.f109341f;
            qx1Var.set(2, new com.tencent.mm.protobuf.g(yVar.f335646v.toByteArray()));
            qx1Var.set(4, Long.valueOf(yVar.f335623d));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
