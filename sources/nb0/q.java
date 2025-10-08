package nb0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import bv4.w;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.qc;
import com.tencent.mm.ui.v9;
import iw1.d0;
import iw1.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import mq4.g0;
import mq4.h0;
import mq4.z;
import mq4.z$$a;
import rd5.t0;
import rd5.u0;

@cv4.b
/* loaded from: classes9.dex */
public class q extends w implements ob0.o {
    public boolean aa(Context context, Bundle bundle, boolean z16, String str) {
        Intent intent = new Intent();
        intent.putExtra("orderhandlerui_checkapp_result", z16);
        if (!x8.K0(str)) {
            intent.putExtra(ConstantsAPI.APP_PACKAGE, str);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        PayReq payReq = new PayReq();
        payReq.fromBundle(intent.getExtras());
        String str2 = payReq.prepayId;
        if (x8.K0(str2)) {
            str2 = "";
        }
        int i16 = bundle.getInt("key_scene", 0);
        m2.j("MicroMsg.WalletManager", "startAppPay scene:%s prepay_id:%s", Integer.valueOf(i16), str2);
        if (i16 == 0) {
            z.f306285a = str2;
            intent.addFlags(268435456);
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_app_pay_orderhandlerui_add_cleartop, 0) == 1) {
                m2.j("MicroMsg.WalletManager", "startAppPay OrderHandlerUI add clear top flag", null);
                intent.addFlags(67108864);
            }
            Map map = h0.f306266a;
            String key = z.f306285a;
            z$$a z__a = new z$$a();
            kotlin.jvm.internal.o.g(key, "key");
            StringBuilder sb6 = new StringBuilder("addOutTimeCheck task:");
            sb6.append(key);
            sb6.append(" times:3500 size:");
            Map map2 = h0.f306266a;
            sb6.append(map2.size());
            m2.j("MicroMsg.WxPayUtil", sb6.toString(), null);
            de5.c cVar = (de5.c) ((LinkedHashMap) map2).get(key);
            if (cVar != null) {
                m2.s("MicroMsg.WxPayUtil", "addOutTimeCheck waring, task:" + key + " is exits, cancel first", null);
                cVar.cancel(false);
                map2.remove(key);
            }
            u0 u0Var = t0.f344539d;
            g0 g0Var = new g0(key, z__a);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            de5.c cVarZ = t0Var.z(g0Var, 3500L, false);
            if (cVarZ == null) {
                m2.e("MicroMsg.WxPayUtil", "addOutTimeCheck failed, task:" + key + " is null", null);
            } else {
                map2.put(key, cVarZ);
            }
        }
        oq4.l.j(context, "wallet_index", ".ui.OrderHandlerUI", intent, null);
        return true;
    }

    public boolean da(MMActivity mMActivity, WalletJsapiData walletJsapiData, int i16, v9 v9Var) {
        if (walletJsapiData == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra("key_req_bind_scene", walletJsapiData.f181683u);
        intent.putExtra("pay_channel", walletJsapiData.f181684v);
        mMActivity.mmSetOnActivityResultCallback(v9Var);
        oq4.l.o(mMActivity, "wallet", ".bind.ui.WalletBindUI", intent, i16, false);
        return true;
    }

    public boolean fa(MMFragmentActivity mMFragmentActivity, WalletJsapiData walletJsapiData, int i16, qc qcVar) {
        if (walletJsapiData == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("WalletJsapiData", walletJsapiData);
        intent.putExtra("requestCode", i16);
        if (qcVar != null) {
            mMFragmentActivity.setMMOnFragmentActivityResult(qcVar);
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletManager", "startJsapiPay MMFragmentActivity %s from %s", mMFragmentActivity, new c4());
        oq4.l.o(mMFragmentActivity, "wallet_index", ".ui.WalletBrandUI", intent, i16, false);
        return true;
    }

    public void ga(Context context, Intent intent, int i16, String str) {
        if (i9.PaymentOpenSdk.k(context, null)) {
            intent.putExtra("key_from_scene", 8);
            intent.putExtra("key_appid", str);
            oq4.l.n(context, "offline", ".ui.WalletOfflineEntranceUI", intent, i16);
        }
    }

    public void ma(Context context, String str, int i16, String str2, int i17, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra("key_qrcode_url", str);
        intent.putExtra("key_channel", i16);
        intent.putExtra("key_web_url", str2);
        intent.putExtra("key_scene", i17);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        oq4.l.j(context, "collect", ".reward.ui.QrRewardSelectMoneyUI", intent, null);
    }
}
