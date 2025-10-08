package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class k3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f143854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(l3 l3Var) {
        super(false);
        this.f143854d = l3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "click f2f lucky", null);
        l3 l3Var = this.f143854d;
        l3Var.f143862g.V1 = false;
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(18);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(14021, 4, Integer.valueOf(l3Var.f143862g.N1));
        oq4.l.h(l3Var.f143862g.getContext(), "luckymoney", ".f2f.ui.LuckyMoneyF2FQRCodeUI");
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_F2F_HB_STRING_SYNC;
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC;
        if (aVarG.d(y2Var, y2Var2)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(y2Var, y2Var2);
            l3Var.f143963d.setVisibility(8);
            g0Var.c(14396, 5);
        }
    }
}
