package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletCloseProgressEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.model.d1;
import rg0.j1;
import tw4.e1;
import wq4.st6;

/* loaded from: classes10.dex */
public class w implements o {

    /* renamed from: a, reason: collision with root package name */
    public String f171182a = "";

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBrandUI f171183b;

    public w(WalletBrandUI walletBrandUI) {
        this.f171183b = walletBrandUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public int a() {
        WalletBrandUI walletBrandUI = this.f171183b;
        m2.j("MicroMsg.WalletBrandUI", "TenpayWalletBrand getGenPrepayFuncId packageExt:%s", walletBrandUI.f171049i.f181674i);
        if (eg4.a.a(walletBrandUI.f171049i.f181674i, "up_")) {
            return 2519;
        }
        if (eg4.a.a(walletBrandUI.f171049i.f181674i, "tax_")) {
            return 2923;
        }
        return eg4.a.a(walletBrandUI.f171049i.f181674i, "dc_") ? 2798 : 398;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public n1 b() {
        WalletBrandUI walletBrandUI = this.f171183b;
        WalletJsapiData walletJsapiData = walletBrandUI.f171049i;
        String str = walletJsapiData.f181669d;
        String str2 = walletJsapiData.f181671f;
        String str3 = walletJsapiData.f181672g;
        String str4 = walletJsapiData.f181674i;
        String str5 = walletJsapiData.f181678p;
        String str6 = walletJsapiData.f181673h;
        String str7 = walletJsapiData.f181680r;
        String str8 = walletJsapiData.f181681s;
        int i16 = walletJsapiData.f181684v;
        int i17 = walletJsapiData.f181682t;
        int i18 = walletJsapiData.f181686x;
        String str9 = walletJsapiData.f181679q;
        d1 oVar = eg4.a.a(str4, "up_") ? new eg4.o(str, str2, str3, str4, str5, str6, str7, str8, i16, i17, i18, str9) : eg4.a.a(str4, "tax_") ? new eg4.n(str, str2, str3, str4, str5, str6, str7, str8, i16, i17, i18, str9) : eg4.a.a(str4, "dc_") ? new eg4.g(str, str2, str3, str4, str5, str6, str7, str8, i16, i17, i18, str9) : new eg4.i(str, str2, str3, str4, str5, str6, str7, str8, i16, i17, i18, str9);
        oVar.setProcessSessionId(System.currentTimeMillis());
        oVar.setProcessName("PayProcess");
        oVar.setScene(walletBrandUI.f171049i.f181682t);
        j1.i();
        j1.n().f345592b.g(oVar);
        return oVar;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public String c() {
        return this.f171182a;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        WalletBrandUI walletBrandUI = this.f171183b;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.WalletBrandUI", "TenpayWalletBrand dialog", null);
            a2.b(walletBrandUI.f171049i.f181682t, "", i17);
            WalletBrandUI walletBrandUI2 = this.f171183b;
            if (walletBrandUI2.f171049i.f181682t == 3) {
                if (x8.K0(str)) {
                    str = walletBrandUI.getString(R.string.krl);
                }
                com.tencent.mm.ui.widget.dialog.g0 g0VarD = e1.D(walletBrandUI2, str, "", walletBrandUI.getString(R.string.kl_), false, new v(this));
                if (g0VarD != null) {
                    g0VarD.setCancelable(false);
                }
                Dialog dialog = walletBrandUI.f171046f;
                if (dialog != null) {
                    dialog.dismiss();
                    walletBrandUI.f171046f = null;
                    return;
                }
                return;
            }
            m2.j("MicroMsg.WalletBrandUI", "TenpayWalletBrand setResult ResultPayFailed", null);
            Intent intent = new Intent();
            if (i16 != 0) {
                i17 = -1;
            }
            intent.putExtra("key_jsapi_pay_onActivityResult", "jsapi_pay_onActivityResult");
            intent.putExtra("key_jsapi_pay_err_code", i17);
            if (x8.K0(str)) {
                str = walletBrandUI.getString(R.string.krl);
            }
            intent.putExtra("key_jsapi_pay_err_msg", str);
            intent.putExtra("key_jsapi_pay_err_dialog_confirm", walletBrandUI.getString(R.string.kl_));
            walletBrandUI.setResult(5, intent);
            walletBrandUI.finish();
            return;
        }
        eg4.i iVar = (eg4.i) n1Var;
        String str2 = iVar.f221209f;
        this.f171182a = str2;
        new WalletCloseProgressEvent().e();
        st6 st6Var = iVar.f221211h;
        if (st6Var != null && !x8.K0(st6Var.f410161d)) {
            m2.j("MicroMsg.WalletBrandUI", "TenpayWalletBrand start WalletMixOrderInfoUI", null);
            Intent intent2 = new Intent();
            intent2.putExtra("prepayId", str2);
            intent2.putExtra("is_jsapi_offline_pay", false);
            intent2.putExtra("pay_gate_url", st6Var.f410161d);
            intent2.putExtra("need_dialog", st6Var.f410163f);
            intent2.putExtra("dialog_text", st6Var.f410164g);
            intent2.putExtra("max_count", st6Var.f410162e.f400957e);
            intent2.putExtra("inteval_time", st6Var.f410162e.f400956d);
            intent2.putExtra("default_wording", st6Var.f410162e.f400958f);
            oq4.l.k(walletBrandUI, "wallet_core", ".ui.WalletMixOrderInfoUI", intent2, true);
            return;
        }
        m2.j("MicroMsg.WalletBrandUI", "TenpayWalletBrand startPay", null);
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str2;
        WalletJsapiData walletJsapiData = walletBrandUI.f171049i;
        payInfo.f181656o = walletJsapiData.f181669d;
        payInfo.f181657p = iVar.f221210g;
        payInfo.f181649e = walletJsapiData.f181682t;
        payInfo.f181661t = str;
        payInfo.f181651g = walletJsapiData.f181684v;
        payInfo.F = iVar.sessionId;
        if (payInfo.f181662u == null) {
            payInfo.f181662u = new Bundle();
        }
        payInfo.f181662u.putString("extinfo_key_20", iVar.f221212i);
        payInfo.f181662u.putString("extinfo_key_21", walletBrandUI.f171049i.D);
        payInfo.f181662u.putString("extinfo_key_22", walletBrandUI.f171049i.E);
        a2.b(payInfo.f181649e, str2, i17);
        mq4.z.e(walletBrandUI, payInfo, 1);
    }
}
