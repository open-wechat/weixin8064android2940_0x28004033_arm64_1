package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Bundle;

/* loaded from: classes3.dex */
public final class s80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v80 f108229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s80(v80 v80Var) {
        super(0);
        this.f108229d = v80Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        vh0.p pVar;
        v80 v80Var = this.f108229d;
        v80Var.f3734d.animate().alpha(0.0f).setDuration(200L).setListener(new r80(v80Var)).start();
        v80Var.f108655t.d();
        Bundle bundle = new Bundle();
        boolean z16 = false;
        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false);
        qb2.nc ncVar = qb2.nc.f334681a;
        th0.q qVarE = ncVar.e();
        if (qVarE != null && (pVar = qVarE.D) != null) {
            z16 = pVar.f381735i;
        }
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", z16);
        v80Var.f108651p.statusChange(aj0.b.T3, bundle);
        th0.q qVarE2 = ncVar.e();
        if (qVarE2 != null) {
            qVarE2.G0();
        }
        return oh5.f0.f319900a;
    }
}
