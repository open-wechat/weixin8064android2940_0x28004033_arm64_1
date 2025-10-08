package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import rg0.j1;
import tw4.e1;
import wq4.us6;

/* loaded from: classes10.dex */
public class l implements o {

    /* renamed from: a, reason: collision with root package name */
    public int f171147a = 0;

    /* renamed from: b, reason: collision with root package name */
    public String f171148b = "";

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletBrandUI f171149c;

    public l(WalletBrandUI walletBrandUI) {
        this.f171149c = walletBrandUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public int a() {
        return 1563;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public n1 b() {
        WalletJsapiData walletJsapiData = this.f171149c.f171049i;
        this.f171147a = walletJsapiData.C;
        fg4.a aVar = new fg4.a(walletJsapiData.f181669d, walletJsapiData.f181672g, walletJsapiData.f181673h, walletJsapiData.f181674i, walletJsapiData.f181678p, walletJsapiData.f181671f, walletJsapiData.f181680r, walletJsapiData.f181681s, walletJsapiData.f181684v, null);
        j1.i();
        j1.n().f345592b.g(aVar);
        return aVar;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public String c() {
        return this.f171148b;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        WalletBrandUI walletBrandUI = this.f171149c;
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof fg4.a)) {
            m2.j("MicroMsg.WalletBrandUI", "hy: gen prepay failed! errType: %d, errCode: %d, errmsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            e1.t(walletBrandUI, str, "", new m(this), new n(this));
            return;
        }
        fg4.a aVar = (fg4.a) n1Var;
        String str2 = aVar.f229212f;
        m2.j("MicroMsg.WalletBrandUI", "hy: gen prepay success! url is: %s", str2);
        this.f171148b = str2;
        us6 us6VarFa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).fa(str2);
        if (us6VarFa != null && !x8.K0(us6VarFa.f411931d)) {
            m2.j("MicroMsg.WalletBrandUI", "start hk native cashier", null);
            Bundle bundle = new Bundle();
            bundle.putString("attach", us6VarFa.f411931d);
            bundle.putInt("cashierType", us6VarFa.f411934g);
            ((mq4.p) bv4.n0.c(mq4.p.class)).handleHKNativeCashier(walletBrandUI.getContext(), bundle, new mq4.j() { // from class: com.tencent.mm.plugin.wallet_index.ui.l$$a
                @Override // mq4.j
                public final void a(int i18) {
                    l lVar = this.f171150a;
                    lVar.getClass();
                    m2.j("MicroMsg.WalletBrandUI", "hkcashier callback, retcode is %s", Integer.valueOf(i18));
                    Intent intent = new Intent();
                    intent.putExtra("is_from_native", "1");
                    WalletBrandUI walletBrandUI2 = lVar.f171149c;
                    if (i18 == 1) {
                        walletBrandUI2.setResult(-1, intent);
                    } else if (i18 == -1 || i18 == -2) {
                        walletBrandUI2.setResult(0, intent);
                    }
                    walletBrandUI2.finish();
                }
            });
            return;
        }
        String str3 = aVar.f229213g;
        if (this.f171147a == 1) {
            Intent intent = new Intent();
            intent.putExtra("url", str2);
            intent.putExtra("jsInjectCode", str3);
            walletBrandUI.setResult(-1, intent);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", str2);
            intent2.putExtra("showShare", true);
            if (!x8.K0(str3)) {
                intent2.putExtra("shouldForceViewPort", true);
                intent2.putExtra("view_port_code", str3);
            }
            r1.W(walletBrandUI.getContext(), intent2);
            walletBrandUI.setResult(-1);
        }
        walletBrandUI.finish();
    }
}
