package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class z4 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f148732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148733e;

    public z4(RemittanceDetailUI remittanceDetailUI, String str) {
        this.f148733e = remittanceDetailUI;
        this.f148732d = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.plugin.wallet_core.utils.x xVar = (com.tencent.mm.plugin.wallet_core.utils.x) obj;
        long jLongValue = ((Long) obj2).longValue();
        RemittanceDetailUI remittanceDetailUI = this.f148733e;
        long j16 = remittanceDetailUI.R1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (jLongValue != j16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "unexpected halfpage callback", null);
        } else {
            remittanceDetailUI.R1 = 0L;
            if (xVar == com.tencent.mm.plugin.wallet_core.utils.x.f170962f) {
                remittanceDetailUI.R6(this.f148732d, "");
            } else if (xVar == com.tencent.mm.plugin.wallet_core.utils.x.f170963g) {
                remittanceDetailUI.finish();
            }
        }
        return f0Var;
    }
}
