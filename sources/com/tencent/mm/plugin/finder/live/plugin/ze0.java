package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class ze0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ef0 f109273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze0(ef0 ef0Var) {
        super(3);
        this.f109273d = ef0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        pe0 fromScene = (pe0) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String giftId = (String) obj3;
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        ef0 ef0Var = this.f109273d;
        if (zBooleanValue && !ph5.z.E(new pe0[]{pe0.f107838h, pe0.f107840m}, fromScene)) {
            ef0Var.w1();
            com.tencent.mm.plugin.finder.live.widget.di diVar = ef0Var.f106509s;
            if (diVar != null) {
                diVar.c(true);
            }
        }
        if (zBooleanValue) {
            aj0.c cVar = ef0Var.f106920g;
            aj0.b bVar = aj0.b.L4;
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_FAN_CLUB_JOIN_GIFT_ID", giftId);
            cVar.statusChange(bVar, bundle);
        } else {
            aj0.c.e(ef0Var.f106920g, aj0.b.M4, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
