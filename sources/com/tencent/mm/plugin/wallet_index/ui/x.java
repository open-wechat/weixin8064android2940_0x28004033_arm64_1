package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.wallet_core.model.a2;
import rg0.j1;

/* loaded from: classes10.dex */
public class x implements o {

    /* renamed from: a, reason: collision with root package name */
    public String f171186a = "";

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBrandUI f171187b;

    public x(WalletBrandUI walletBrandUI) {
        this.f171187b = walletBrandUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public int a() {
        return 2755;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public n1 b() {
        WalletBrandUI walletBrandUI = this.f171187b;
        WalletJsapiData walletJsapiData = walletBrandUI.f171049i;
        eg4.h hVar = new eg4.h(walletJsapiData.f181669d, walletJsapiData.f181671f, walletJsapiData.f181672g, walletJsapiData.f181674i, walletJsapiData.f181678p, walletJsapiData.f181673h, walletJsapiData.f181680r, walletJsapiData.f181681s, walletJsapiData.f181684v, walletJsapiData.f181682t, walletJsapiData.f181687y);
        hVar.setProcessSessionId(System.currentTimeMillis());
        hVar.setProcessName("PayProcess");
        hVar.setScene(walletBrandUI.f171049i.f181682t);
        j1.i();
        j1.n().f345592b.g(hVar);
        return hVar;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public String c() {
        return this.f171186a;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        WalletBrandUI walletBrandUI = this.f171187b;
        if (i16 != 0 || i17 != 0) {
            walletBrandUI.finish();
            return;
        }
        eg4.h hVar = (eg4.h) n1Var;
        String str2 = hVar.f221205f;
        this.f171186a = str2;
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str2;
        WalletJsapiData walletJsapiData = walletBrandUI.f171049i;
        payInfo.f181656o = walletJsapiData.f181669d;
        payInfo.f181657p = hVar.f221206g;
        int i18 = walletJsapiData.f181682t;
        payInfo.f181649e = i18;
        payInfo.f181661t = str;
        payInfo.f181651g = walletJsapiData.f181684v;
        payInfo.F = hVar.sessionId;
        a2.b(i18, str2, i17);
        mq4.z.e(walletBrandUI, payInfo, 1);
    }
}
