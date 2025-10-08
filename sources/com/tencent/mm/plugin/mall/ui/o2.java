package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.TableCellClickEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import wq4.d96;
import wq4.jh5;
import wq4.q66;
import wq4.z95;

/* loaded from: classes4.dex */
public class o2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ q66 f139682d;

    /* renamed from: e */
    public final /* synthetic */ j11.z0 f139683e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.wallet_core.utils.x1 f139684f;

    /* renamed from: g */
    public final /* synthetic */ MallWalletSectionCellView f139685g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(MallWalletSectionCellView mallWalletSectionCellView, q66 q66Var, j11.z0 z0Var, com.tencent.mm.plugin.wallet_core.utils.x1 x1Var) {
        super(false);
        this.f139685g = mallWalletSectionCellView;
        this.f139682d = q66Var;
        this.f139683e = z0Var;
        this.f139684f = x1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        String str;
        Bundle bundle = new Bundle();
        bundle.putInt("key_tiny_app_scene", TXLiveConstants.PUSH_EVT_ROOM_OUT);
        bundle.putString("realname_verify_process_jump_plugin", "mall");
        bundle.putString("realname_verify_process_jump_activity", ".ui.MallWalletUI");
        MallWalletSectionCellView mallWalletSectionCellView = this.f139685g;
        Context context = mallWalletSectionCellView.getContext();
        q66 q66Var = this.f139682d;
        com.tencent.mm.plugin.wallet_core.utils.y1.d(context, q66Var.f408076n, bundle, this.f139683e, this.f139684f, null);
        TableCellClickEvent tableCellClickEvent = new TableCellClickEvent();
        tableCellClickEvent.f52220g.f213362a = q66Var.f408074i;
        tableCellClickEvent.e();
        int i16 = MallWalletSectionCellView.f139523v;
        mallWalletSectionCellView.b();
        z95 z95Var = q66Var.f408073h;
        int i17 = 3;
        str = "";
        if (z95Var != null && !x8.K0(z95Var.f415859e)) {
            MallWalletSectionCellView.a(mallWalletSectionCellView, q66Var.f408073h.f415859e);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, q66Var.f408073h.f415859e, 3, "");
            if ("Lqt".equals(q66Var.f408073h.f415859e)) {
                String str2 = q66Var.f408073h.f415859e;
                mallWalletSectionCellView.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletSectionCellView", "lqtOnClickRedDotReq, redDotID: %s", str2);
                new com.tencent.mm.plugin.wallet.balance.model.lqt.b0(str2).j().i(new p2(mallWalletSectionCellView));
            }
        }
        jh5 jh5Var = q66Var.f408076n;
        int i18 = jh5Var.f402373d;
        if (i18 == 1) {
            str = jh5Var.f402374e;
            i17 = 1;
        } else if (i18 == 2) {
            d96 d96Var = jh5Var.f402375f;
            str = d96Var != null ? d96Var.f397241d : "";
            i17 = 2;
        } else if (i18 == 4) {
            str = jh5Var.f402374e;
        } else {
            i17 = 0;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16502, 2, str, Integer.valueOf(i17));
    }
}
