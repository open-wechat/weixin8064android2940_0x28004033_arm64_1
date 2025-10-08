package com.tencent.mm.plugin.mall.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import tw4.t4;

/* loaded from: classes10.dex */
public class w1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139733d;

    public w1(MallIndexUIv2 mallIndexUIv2) {
        this.f139733d = mallIndexUIv2;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        MallIndexUIv2 mallIndexUIv2 = this.f139733d;
        rf4.x0 x0Var = (rf4.x0) mallIndexUIv2.N.get(menuItem.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "selected pay manga label, jump type = " + x0Var.f345159b, null);
        int i17 = x0Var.f345159b;
        if (i17 == 1) {
            if (x8.K0(x0Var.f345160c)) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.a0(mallIndexUIv2.getContext(), x0Var.f345160c, false);
            return;
        }
        if (i17 != 2) {
            if (i17 == 5) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23388, 2, 2);
                oq4.l.m(mallIndexUIv2.getContext(), "wallet_core", ".ui.WalletSwitchWalletCurrencyUI", 65281);
                return;
            } else {
                if (i17 != 9) {
                    return;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23388, 2, 1);
                oq4.l.h(mallIndexUIv2.getContext(), "mall", ".ui.MallFunctionSettingsUI");
                return;
            }
        }
        if (x8.K0(x0Var.f345161d)) {
            return;
        }
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str = x0Var.f345161d;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = x0Var.f345162e;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = 1066;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
    }
}
