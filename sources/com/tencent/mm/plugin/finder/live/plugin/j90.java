package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx1;

/* loaded from: classes.dex */
public final class j90 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w90 f107062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j90(w90 w90Var, Continuation continuation) {
        super(2, continuation);
        this.f107062e = w90Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j90(this.f107062e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j90) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107061d;
        w90 w90Var = this.f107062e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = w90Var.f108836n;
            this.f107061d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j(w90Var.f108833h, "[launchDismissJob] after " + w90Var.f108836n, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(0, 19);
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
