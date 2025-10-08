package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import dl.jx;

/* loaded from: classes10.dex */
public class n5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Orders.ShowInfo f170481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170482e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(WalletOrderInfoNewUI walletOrderInfoNewUI, Orders.ShowInfo showInfo) {
        super(false);
        this.f170482e = walletOrderInfoNewUI;
        this.f170481d = showInfo;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Orders.ShowInfo showInfo = this.f170481d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onClick jump tinyApp, linkWeApp:%s, linkAddr:%s", showInfo.f169780i, showInfo.f169781m);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str = showInfo.f169780i;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = showInfo.f169781m;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = w51.d.CTRL_INDEX;
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170482e;
        jxVar.f213340e = walletOrderInfoNewUI.f169992n;
        jxVar.f213338c = 0;
        jxVar.f213341f = walletOrderInfoNewUI;
        startAppBrandUIFromOuterEvent.e();
    }
}
