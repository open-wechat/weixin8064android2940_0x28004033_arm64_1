package com.tencent.mm.plugin.offline.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes9.dex */
public class a3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f143788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(b3 b3Var) {
        super(false);
        this.f143788d = b3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "click aa", null);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(16);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        b3 b3Var = this.f143788d;
        g0Var.c(14021, 3, Integer.valueOf(b3Var.f143794g.N1));
        Intent intent = new Intent();
        int i16 = b3Var.f143794g.f143744u1;
        if (i16 == 1) {
            intent.putExtra("enter_scene", 2);
        } else if (i16 == 2) {
            intent.putExtra("enter_scene", 4);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOfflineCoinPurseUI", "unknown scene: %s", Integer.valueOf(i16));
        }
        oq4.l.j(b3Var.f143794g.getContext(), "aa", ".ui.AAEntranceUI", intent, null);
        b3Var.f143794g.V1 = false;
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_GROUP_PAY_STRING_SYNC;
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC;
        if (aVarG.d(y2Var, y2Var2)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(y2Var, y2Var2);
            b3Var.f143963d.setVisibility(8);
            g0Var.c(14396, 4);
        }
    }
}
