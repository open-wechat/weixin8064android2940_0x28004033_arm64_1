package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import rg0.j1;

/* loaded from: classes10.dex */
public class u implements o {

    /* renamed from: a, reason: collision with root package name */
    public String f171176a = "";

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBrandUI f171177b;

    public u(WalletBrandUI walletBrandUI) {
        this.f171177b = walletBrandUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public int a() {
        return com.tencent.mm.minigame.download.mmdownloader.d.CTRL_INDEX;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public n1 b() {
        WalletJsapiData walletJsapiData = this.f171177b.f171049i;
        gg4.a aVar = new gg4.a(walletJsapiData.f181669d, walletJsapiData.f181671f, walletJsapiData.f181672g, walletJsapiData.f181674i, walletJsapiData.f181678p, walletJsapiData.f181673h, walletJsapiData.f181680r, walletJsapiData.f181681s, walletJsapiData.f181684v);
        j1.i();
        j1.n().f345592b.g(aVar);
        return aVar;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public String c() {
        return this.f171176a;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        gg4.a aVar = (gg4.a) n1Var;
        String str2 = aVar.f246889f;
        this.f171176a = str2;
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str2;
        WalletBrandUI walletBrandUI = this.f171177b;
        WalletJsapiData walletJsapiData = walletBrandUI.f171049i;
        payInfo.f181656o = walletJsapiData.f181669d;
        payInfo.f181657p = aVar.f246890g;
        payInfo.f181649e = walletJsapiData.f181682t;
        payInfo.f181661t = str;
        payInfo.f181651g = walletJsapiData.f181684v;
        mq4.z.e(walletBrandUI, payInfo, 1);
    }
}
