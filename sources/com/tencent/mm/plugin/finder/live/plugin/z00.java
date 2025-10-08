package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class z00 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m10 f109195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aj0.c f109196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z00(m10 m10Var, aj0.c cVar) {
        super(2);
        this.f109195d = m10Var;
        this.f109196e = cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        m10 m10Var = this.f109195d;
        com.tencent.mm.sdk.platformtools.m2.j(m10Var.f107382q, "getWeCoinBalance: " + jLongValue, null);
        if (jLongValue >= 0) {
            ((zd2.v0) m10Var.P0(zd2.v0.class)).t5(jLongValue);
            z52.h hVar = m10Var.f107389x;
            if (hVar != null) {
                aj0.b bVar = aj0.b.T1;
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", hVar.field_rewardProductId);
                bundle.putBoolean("PARAM_FINDER_LIVE_SEND_GIFT_FROM_ONECLICK", true);
                this.f109196e.statusChange(bVar, bundle);
            }
        }
        return oh5.f0.f319900a;
    }
}
