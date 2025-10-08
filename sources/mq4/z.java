package mq4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import nt0.w1;

/* loaded from: classes10.dex */
public abstract class z {

    /* renamed from: a */
    public static String f306285a = "";

    public static boolean a(Context context, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_scene_balance_manager", i16);
        if (w1.J()) {
            oq4.l.j(context, "wallet_payu", ".balance.ui.WalletPayUBalanceManagerUI", intent, null);
            return true;
        }
        if (((p) n0.c(p.class)).startWalletBalanceEntryUseCase(context)) {
            return true;
        }
        oq4.l.j(context, "wallet", ".balance.ui.WalletBalanceManagerUI", intent, null);
        return true;
    }

    public static boolean b(Context context, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_req_bind_scene", 5);
        intent.putExtra("key_offline_add_fee", i16);
        oq4.l.j(context, "wallet", ".bind.ui.WalletBindUI", intent, null);
        return true;
    }

    public static boolean c(MMActivity mMActivity, WalletJsapiData walletJsapiData, int i16, v9 v9Var) {
        if (walletJsapiData == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("WalletJsapiData", walletJsapiData);
        intent.putExtra("requestCode", i16);
        if (v9Var != null) {
            mMActivity.mmSetOnActivityResultCallback(v9Var);
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletManager", "startJsapiPay MMActivity %s from %s", mMActivity, new c4());
        oq4.l.o(mMActivity, "wallet_index", ".ui.WalletBrandUI", intent, i16, false);
        return true;
    }

    public static boolean d(Context context, Bundle bundle) {
        m2.j("MicroMsg.WalletManager", " walletMallV2 switch is \uff1a%s", Boolean.TRUE);
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        oq4.l.j(context, "mall", ".ui.MallIndexUIv2", intent, null);
        return true;
    }

    public static boolean e(Context context, PayInfo payInfo, int i16) {
        f(context, false, "", payInfo, null, new Intent(), i16);
        return true;
    }

    public static boolean f(Context context, boolean z16, String str, PayInfo payInfo, String str2, Intent intent, int i16) {
        int i17 = payInfo.f181649e;
        if (2 == i17 || 1 == i17 || 4 == i17 || 36 == i17) {
            payInfo.f181652h = false;
        } else {
            payInfo.f181652h = true;
        }
        if (i17 == 4 || i17 == 1 || 36 == i17 || 8 == i17) {
            payInfo.f181653i = true;
        } else {
            payInfo.f181653i = false;
        }
        payInfo.Q = str2;
        intent.putExtra("key_pay_info", payInfo);
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_force_use_bind_serail", str);
        intent.putExtra("key_is_force_use_given_card", z16);
        if (context instanceof Activity) {
            intent.putExtra("key_context_hashcode", context.hashCode());
            m2.j("MicroMsg.WalletManager", "startPay context %s %s", context, Integer.valueOf(context.hashCode()));
        }
        if (!x8.K0("")) {
            intent.putExtra("key_is_use_default_card", "");
        }
        m2.j("MicroMsg.WalletManager", "startPay context %s from %s", context, new c4());
        intent.putExtra("key_receiver_true_name", str2);
        if (w1.J()) {
            oq4.l.n(context, "wallet_payu", ".pay.ui.WalletPayUPayUI", intent, i16);
        } else {
            oq4.l.n(context, "wallet", ".pay.ui.WalletPayUI", intent, i16);
        }
        return true;
    }

    public static boolean g(MMActivity mMActivity, String str, Map map, int i16, v9 v9Var) {
        WalletJsapiData walletJsapiData = new WalletJsapiData();
        walletJsapiData.A = 4;
        walletJsapiData.U = str;
        walletJsapiData.T = map;
        Intent intent = new Intent();
        intent.putExtra("WalletJsapiData", walletJsapiData);
        intent.putExtra("requestCode", i16);
        if (v9Var != null) {
            mMActivity.mmSetOnActivityResultCallback(v9Var);
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletManager", "startPayComponent context %s from %s", mMActivity, new c4());
        oq4.l.o(mMActivity, "wallet_index", ".ui.WalletBrandUI", intent, i16, false);
        return true;
    }

    public static boolean h(Context context, int i16, String str, int i17, ee4.a aVar) {
        i(context, i16, str, i17, aVar, null);
        return true;
    }

    public static boolean i(Context context, int i16, String str, int i17, ee4.a aVar, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        intent.putExtra("receiver_name", str);
        if (i17 > 0) {
            intent.putExtra("pay_channel", i17);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        ee4.a.e(aVar, intent);
        if (w1.J()) {
            oq4.l.j(context, "wallet_payu", ".remittance.ui.PayURemittanceAdapterUI", intent, null);
        } else if (w1.A()) {
            oq4.l.j(context, "remittance", ".ui.RemittanceAdapterUI", intent, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(12097, 12, 0, Long.valueOf(System.currentTimeMillis()));
            g0Var.c(11850, 7, 1);
        } else {
            oq4.l.j(context, "remittance", ".ui.RemittanceAdapterUI", intent, null);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.c(12097, 12, 0, Long.valueOf(System.currentTimeMillis()));
            g0Var2.c(11850, 3, 1);
        }
        return true;
    }

    public static void j(Context context, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", i16);
        oq4.l.j(context, "collect", ".ui.CollectAdapterUI", intent, null);
    }
}
