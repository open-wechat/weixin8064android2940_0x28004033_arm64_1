package com.tencent.mm.plugin.wallet.pay.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.a2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168735d;

    public c0(WalletPayUI walletPayUI) {
        this.f168735d = walletPayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zX = me4.f1.aa().da().x();
        WalletPayUI walletPayUI = this.f168735d;
        if (zX) {
            PayInfo payInfo = walletPayUI.f168717v;
            a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 6, "");
        }
        if (walletPayUI.f168696f.P == 1) {
            if (me4.f1.aa().da().x()) {
                PayInfo payInfo2 = walletPayUI.f168717v;
                a2.a(payInfo2 == null ? 0 : payInfo2.f181649e, payInfo2 == null ? "" : payInfo2.f181654m, 5, "");
            }
            walletPayUI.getClass();
            Bundle bundle = new Bundle();
            Orders orders = walletPayUI.f168696f;
            if (orders != null) {
                bundle.putString("key_reqKey", orders.f169643e);
                List list = walletPayUI.f168696f.M;
                if (list != null && ((ArrayList) list).size() > 0) {
                    bundle.putString("key_TransId", ((Orders.Commodity) ((ArrayList) walletPayUI.f168696f.M).get(0)).f169684r);
                }
                bundle.putLong("key_SessionId", walletPayUI.P);
            }
            PayInfo payInfo3 = walletPayUI.f168717v;
            if (payInfo3 != null) {
                bundle.putInt("key_scene", payInfo3.f181649e);
            }
            PayInfo payInfo4 = walletPayUI.f168717v;
            if (payInfo4 == null || payInfo4.f181649e != 11) {
                bundle.putInt("key_bind_scene", 0);
            } else {
                bundle.putInt("key_bind_scene", 13);
            }
            bundle.putBoolean("key_need_bind_response", true);
            bundle.putInt("key_req_bind_scene", 0);
            bundle.putBoolean("key_is_bind_bankcard", true);
            bundle.putBoolean("key_is_oversea", !walletPayUI.a7());
            com.tencent.mm.wallet_core.a.j(walletPayUI, pe4.a.class, bundle, null);
        } else {
            m2.j(walletPayUI.f168695e, "SimpleReg , assigned userinfo pay! payWithNewBankcard", null);
            if (me4.f1.aa().da().x()) {
                PayInfo payInfo5 = walletPayUI.f168717v;
                a2.a(payInfo5 == null ? 0 : payInfo5.f181649e, payInfo5 == null ? "" : payInfo5.f181654m, 5, "");
            }
            walletPayUI.e7(false, 0, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
