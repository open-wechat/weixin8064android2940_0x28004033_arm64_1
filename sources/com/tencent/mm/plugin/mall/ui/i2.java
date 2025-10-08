package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes9.dex */
public class i2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f139632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(j2 j2Var) {
        super(false);
        this.f139632d = j2Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(5);
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 1);
        j2 j2Var = this.f139632d;
        oq4.l.j(j2Var.f139641h.getContext(), "offline", ".ui.WalletOfflineEntranceUI", intent, null);
        com.tencent.mm.wallet_core.model.n1.d(9, 0);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11850, 5, 0);
        g0Var.c(14419, j2Var.f139641h.f139489m, 1);
    }
}
