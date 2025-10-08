package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.model.n1;
import java.util.ArrayList;
import wq4.oo3;
import wq4.xr4;

/* loaded from: classes10.dex */
public class y0 implements d {

    /* renamed from: a */
    public final int f171190a = hashCode() & 65535;

    /* renamed from: b */
    public f f171191b = null;

    /* renamed from: c */
    public final e f171192c;

    /* renamed from: d */
    public final IListener f171193d;

    public y0(e eVar, IListener iListener) {
        m2.j("MicroMsg.WeiXinWallet", "WeiXinWallet create", null);
        this.f171192c = eVar;
        this.f171193d = iListener;
        iListener.alive();
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public int a() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public void b(MMActivity mMActivity) {
        m2.j("MicroMsg.WeiXinWallet", "WeiXinWallet onDestroy", null);
        this.f171193d.dead();
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public boolean c(MMActivity mMActivity, int i16, int i17, Intent intent) {
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        int i18 = this.f171190a;
        objArr[2] = Integer.valueOf(i18);
        objArr[3] = Boolean.valueOf(intent == null);
        m2.j("MicroMsg.WeiXinWallet", "onPayEnd requestCode : %d,payResult : %d,SIMPLE_PAY : %d, data is null : %b", objArr);
        if (i16 == i18 && this.f171191b != null) {
            eg4.f fVarA = i17 == -1 ? (intent == null || intent.getIntExtra("key_jsapi_pay_err_code", 0) != 0) ? eg4.f.a(5) : eg4.f.a(0) : i17 == 0 ? eg4.f.a(1) : eg4.f.a(6);
            m2.j("MicroMsg.WeiXinWallet", "wxpay result : %s", fVarA);
            e eVar = this.f171192c;
            this.f171191b.a(fVarA, new dg4.e(eVar.f171126l, eVar.f171124j, eVar.f171123i, eVar.f171122h));
            this.f171191b = null;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public void d(MMActivity mMActivity, ArrayList arrayList, f fVar, boolean z16) {
        m2.j("MicroMsg.WeiXinWallet", "WeiXinWallet restorePurchase", null);
        if (fVar != null) {
            eg4.f fVarA = eg4.f.a(0);
            e eVar = this.f171192c;
            fVar.a(fVarA, new dg4.e(eVar.f171126l, eVar.f171124j, eVar.f171123i, eVar.f171122h));
        }
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public void e(MMActivity mMActivity, boolean z16) {
        m2.j("MicroMsg.WeiXinWallet", "WeiXinWallet restorePurchase", null);
        Intent intent = new Intent();
        intent.putExtra("key_err_code", 0);
        intent.putExtra("key_err_msg", "");
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public int f(MMActivity mMActivity, f fVar) {
        e eVar = this.f171192c;
        m2.j("MicroMsg.WeiXinWallet", "[alex] WeiXinWallet launchPay MiniProgram:%b,taskid:%d,scene:%d,rawscene:%d", Boolean.valueOf(eVar.f171128n), Integer.valueOf(mMActivity.getTaskId()), Integer.valueOf(eVar.f171132r), Integer.valueOf(eVar.f171133s));
        n1.f200594a = System.currentTimeMillis();
        this.f171191b = fVar;
        boolean z16 = eVar.f171128n;
        int i16 = this.f171190a;
        if (z16) {
            oo3 oo3Var = eVar.f171117c;
            if (oo3Var != null) {
                WalletJsapiData walletJsapiData = new WalletJsapiData();
                xr4 xr4Var = oo3Var.f406698i;
                walletJsapiData.f181669d = xr4Var.f414591d;
                walletJsapiData.f181673h = xr4Var.f414592e;
                walletJsapiData.f181672g = xr4Var.f414593f;
                walletJsapiData.f181674i = xr4Var.f414595h;
                walletJsapiData.f181671f = xr4Var.f414594g;
                walletJsapiData.f181678p = oo3Var.f406697h;
                walletJsapiData.f181682t = oo3Var.f406693d;
                walletJsapiData.f181684v = 33;
                walletJsapiData.F = "key_from_scene_appbrandgame";
                walletJsapiData.f181683u = i16;
                int i17 = eVar.f171132r;
                if (i17 > 0) {
                    walletJsapiData.f181686x = i17;
                }
                mq4.z.c(mMActivity, walletJsapiData, i16, null);
            } else {
                m2.e("MicroMsg.WeiXinWallet", "[alex] mIapData.iapWxPayData is null", null);
            }
        } else {
            boolean zIsSwitch2InWxAppPay = ((mq4.p) bv4.n0.c(mq4.p.class)).isSwitch2InWxAppPay(eVar.f171117c.f406695f);
            m2.j("MicroMsg.WeiXinWallet", "doEmojiReward, isSwitch2InWxAppPay:%b", Boolean.valueOf(zIsSwitch2InWxAppPay));
            if (zIsSwitch2InWxAppPay) {
                Bundle bundle = new Bundle();
                bundle.putString("prepayId", eVar.f171117c.f406695f);
                bundle.putInt("payScene", 5);
                bundle.putInt("payChannel", 0);
                ((mq4.p) bv4.n0.c(mq4.p.class)).startInWxAppPayUseCase(mMActivity, bundle);
            } else {
                PayInfo payInfo = new PayInfo();
                oo3 oo3Var2 = eVar.f171117c;
                payInfo.f181654m = oo3Var2.f406695f;
                payInfo.f181658q = oo3Var2.f406696g;
                payInfo.f181659r = oo3Var2.f406697h;
                payInfo.f181649e = 5;
                mq4.z.e(mMActivity, payInfo, i16);
            }
        }
        m2.e("MicroMsg.WeiXinWallet", "launchPay return SIMPLE_PAY:%d", Integer.valueOf(i16));
        return i16;
    }
}
