package com.tencent.mm.plugin.offline.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import dl.kx;

/* loaded from: classes10.dex */
public class n2 extends b4 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bankcard f143881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p2 f143882h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(p2 p2Var, Context context, Bankcard bankcard) {
        super(context);
        this.f143882h = p2Var;
        this.f143881g = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.b4, android.text.style.ClickableSpan
    public void onClick(View view) {
        Bankcard bankcard = this.f143881g;
        String str = bankcard.field_forbid_url;
        boolean zI0 = bankcard.I0();
        p2 p2Var = this.f143882h;
        if (!zI0 || !x8.K0(str)) {
            Intent intent = new Intent();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "go to url %s", str);
            intent.putExtra("rawUrl", str);
            intent.putExtra("geta8key_username", nt0.w1.s());
            intent.putExtra("pay_channel", 1);
            com.tencent.mm.wallet_core.ui.r1.W(p2Var.f143895e.getContext(), intent);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "goto appbrand", null);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str2 = bankcard.f169552i3;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str2;
        jxVar.f213337b = bankcard.f169553j3;
        jxVar.f213339d = 1137;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
        kx kxVar = startAppBrandUIFromOuterEvent.f52196h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "goto appbrand result:%s", Boolean.valueOf(kxVar.f213451a));
        if (!kxVar.f213451a) {
            p2Var.f143895e.A1 = 0;
            return;
        }
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = p2Var.f143895e;
        walletOfflineCoinPurseUI.A1 = 1;
        walletOfflineCoinPurseUI.B1.c();
    }
}
