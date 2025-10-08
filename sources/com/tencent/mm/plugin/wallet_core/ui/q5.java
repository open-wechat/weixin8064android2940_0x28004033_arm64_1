package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import dl.jx;

/* loaded from: classes10.dex */
public class q5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Orders.Commodity f170551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170552e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(WalletOrderInfoNewUI walletOrderInfoNewUI, Orders.Commodity commodity) {
        super(false);
        this.f170552e = walletOrderInfoNewUI;
        this.f170551d = commodity;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170552e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "click tiny app, userName: %s, path: %s, version: %s", walletOrderInfoNewUI.f169999r, walletOrderInfoNewUI.f170001s, Integer.valueOf(walletOrderInfoNewUI.f170003t));
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str = walletOrderInfoNewUI.f169999r;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = walletOrderInfoNewUI.f170001s;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = 1034;
        boolean z17 = false;
        jxVar.f213338c = 0;
        int i16 = walletOrderInfoNewUI.f170003t;
        if (i16 > 0) {
            jxVar.f213344i = i16;
        }
        jxVar.f213341f = walletOrderInfoNewUI;
        startAppBrandUIFromOuterEvent.e();
        Orders.Commodity commodity = this.f170551d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(commodity.D.f169766i) && commodity.D.f169767m > 0) {
            z17 = true;
        }
        walletOrderInfoNewUI.E1 = z17;
        if (walletOrderInfoNewUI.E1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14118, walletOrderInfoNewUI.f169992n, walletOrderInfoNewUI.getPayReqKey(), 3);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14118, walletOrderInfoNewUI.f169992n, walletOrderInfoNewUI.getPayReqKey(), 1);
        }
    }
}
