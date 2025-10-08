package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class j2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138422e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(LuckyMoneyDetailUI luckyMoneyDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        super(false);
        this.f138422e = luckyMoneyDetailUI;
        this.f138421d = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.wallet.balance.model.lqt.u0 u0Var;
        int i16 = LuckyMoneyDetailUI.f137356j3;
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138422e;
        luckyMoneyDetailUI.getClass();
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.f138421d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "onClick tips, jumpChangeType: %s, url: %s", Integer.valueOf(z0Var.R), z0Var.N);
        boolean z16 = false;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(z0Var.N)) {
            int i17 = z0Var.R;
            if (i17 != 1) {
                if (i17 == 2) {
                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyDetailUI.getContext(), z0Var.N, true);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 1, z0Var.N);
                } else if (i17 == 3) {
                    try {
                        JSONObject jSONObject = new JSONObject(z0Var.N);
                        String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
                        String strOptString2 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                        jxVar.f213336a = strOptString;
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        jxVar.f213337b = strOptString2;
                        jxVar.f213339d = 1100;
                        jxVar.f213338c = 0;
                        jxVar.f213341f = luckyMoneyDetailUI;
                        startAppBrandUIFromOuterEvent.e();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 1, z0Var.N);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyDetailUI", e16, "handle jump weapp error: %s", e16.getMessage());
                    }
                }
                z16 = true;
            } else {
                if (z0Var.N.startsWith("weixin://wcpay/lqtdetail") || z0Var.N.startsWith("weixin://wcpay/lqt/detail")) {
                    com.tencent.mm.plugin.wallet.balance.model.lqt.b3.b(z0Var.N);
                    if (!((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(luckyMoneyDetailUI.getContext())) {
                        oq4.l.h(luckyMoneyDetailUI.getContext(), "wallet", ".balance.ui.lqt.WalletLqtDetailUI");
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 1, z0Var.N);
                } else if (z0Var.N.startsWith("weixin://wcpay/lqt/save")) {
                    com.tencent.mm.plugin.wallet.balance.model.lqt.b3.b(z0Var.N);
                    String strA = com.tencent.mm.plugin.wallet.balance.model.lqt.b3.a(z0Var.N);
                    com.tencent.mm.plugin.wallet.balance.model.lqt.z0 z0Var2 = (com.tencent.mm.plugin.wallet.balance.model.lqt.z0) new y55.i().a(luckyMoneyDetailUI, com.tencent.mm.plugin.wallet.balance.model.lqt.z0.class);
                    if (z0Var2 == null || (u0Var = z0Var2.f167729b) == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "fetchLqtDetail() interactorGlueApi == null || interactorGlueApi.fetchLqtDetail == null", null);
                    } else {
                        Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(luckyMoneyDetailUI, false, false, null);
                        ((e65.q) u0Var.b().s(new m2(luckyMoneyDetailUI, z0Var2, dialogE, strA))).p(new k2(luckyMoneyDetailUI, dialogE));
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 1, z0Var.N);
                }
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        if (TextUtils.isEmpty(z0Var.N)) {
            com.tencent.mm.wallet_core.ui.r1.s0(12, 1);
            mq4.z.a(luckyMoneyDetailUI.getContext(), 1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 0, "");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "detail.changeUrl is empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "detail.changeUrl:" + z0Var.N, null);
        if (z0Var.N.startsWith("weixin://wxpay")) {
            com.tencent.mm.wallet_core.ui.r1.s0(12, 1);
            mq4.z.a(luckyMoneyDetailUI.getContext(), 1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 0, z0Var.N);
        } else {
            com.tencent.mm.wallet_core.ui.r1.s0(7, 1);
            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyDetailUI.getContext(), z0Var.N, true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13184, 1, z0Var.N);
        }
    }
}
