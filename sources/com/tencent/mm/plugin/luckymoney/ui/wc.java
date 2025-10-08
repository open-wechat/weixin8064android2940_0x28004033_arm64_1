package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import wq4.d60;
import wq4.ja5;
import wq4.v43;

/* loaded from: classes10.dex */
public final class wc implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xc f138986a;

    public wc(xc xcVar) {
        this.f138986a = xcVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[startRequestRedDotInfoCgi] respone : " + fVar, null);
        if (fVar.f66523d != null && fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[startRequestRedDotInfoCgi] resp.effectiveEndTime: " + ((v43) fVar.f66523d).f412228e, null);
            if (((v43) fVar.f66523d).f412228e > 0) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_EFFECTIVEENDTIME_INT_SYNC, Integer.valueOf(((v43) fVar.f66523d).f412228e));
            }
            d60 d60Var = ((v43) fVar.f66523d).f412227d;
            if (d60Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[startRequestRedDotInfoCgi] resp type : " + d60Var.f397145h + ", is_show\uff1a" + d60Var.f397141d + "\u3001version: " + d60Var.f397144g, null);
                boolean z16 = d60Var.f397141d;
                xc xcVar = this.f138986a;
                if (z16) {
                    com.tencent.mm.protobuf.f resp = fVar.f66523d;
                    kotlin.jvm.internal.o.f(resp, "resp");
                    xc.B3(xcVar, (v43) resp);
                } else {
                    AppCompatActivity activity = xcVar.getActivity();
                    LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
                    ja5 ja5VarW6 = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.W6() : null;
                    if (ja5VarW6 != null && !com.tencent.mm.sdk.platformtools.x8.K0(ja5VarW6.f402205e) && !com.tencent.mm.sdk.platformtools.x8.K0(d60Var.f397144g)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[startRequestRedDotInfoCgi] is_show: false\uff0c local version: " + ja5VarW6.f402205e, null);
                        if (wk5.i0.o(ja5VarW6.f402205e, d60Var.f397144g, false, 2, null)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIRedDotUIC", "[startRequestRedDotInfoCgi] is_show: false, version equal to local reddot, handle it", null);
                            com.tencent.mm.protobuf.f resp2 = fVar.f66523d;
                            kotlin.jvm.internal.o.f(resp2, "resp");
                            xc.B3(xcVar, (v43) resp2);
                        }
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewPrepareUIRedDotUIC", "[startRequestRedDotInfoCgi] svr reddot info is null", null);
            }
        }
        return null;
    }
}
