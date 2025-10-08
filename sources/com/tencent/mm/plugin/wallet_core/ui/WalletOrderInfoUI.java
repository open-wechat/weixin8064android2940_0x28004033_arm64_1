package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletOrderInfoUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Orders f170040e;

    /* renamed from: f, reason: collision with root package name */
    public String f170041f;

    /* renamed from: g, reason: collision with root package name */
    public final nt0.y7 f170042g = new a7(this);

    public String L6(String str, String str2, String str3, String str4, String str5) {
        try {
            String strEncode = URLEncoder.encode(URLEncoder.encode(str5, ProtocolPackage.ServerEncoding), ProtocolPackage.ServerEncoding);
            if (str.indexOf("%7Breqkey%7D") > 0 || str.indexOf("%7Btransid%7D") > 0 || str.indexOf("%7Bphone%7D") > 0 || str.indexOf("%7Bremark%7D") > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoUI", "concat url 1: ", null);
                str = str.replace("%7Breqkey%7D", str2).replace("%7Btransid%7D", str3).replace("%7Bphone%7D", str4).replace("%7Bremark%7D", strEncode);
            } else if (str.indexOf("{reqkey}") > 0 || str.indexOf("{transid}") > 0 || str.indexOf("{phone}") > 0 || str.indexOf("{remark}") > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoUI", "concat url 2: ", null);
                str = str.replace("{reqkey}", str2).replace("{transid}", str3).replace("{phone}", str4).replace("{remark}", strEncode);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoUI", "concat url 3: ", null);
                str = str + String.format("?reqkey=%s&transid=%s&phone=%s&remark=%s", str2, str3, str4, strEncode);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOrderInfoUI", e16, "", new Object[0]);
        }
        return str;
    }

    public void M6(String str) {
        doSceneProgress(new jf4.f0(str));
    }

    public void N6(String str, int i16) {
        doSceneProgress(new jf4.f0(str, i16));
    }

    public Orders O6() {
        return (Orders) getInput().getParcelable("key_orders");
    }

    public void P6(Orders orders) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.WalletOrderInfoUI", "goToOrderInfoUI, is_use_new_paid_succ_page: %d", Integer.valueOf(orders.V));
        if (orders.V == 1) {
            getProcess().B(this, WalletOrderInfoNewUI.class, getInput());
        } else {
            getProcess().B(this, WalletOrderInfoOldUI.class, getInput());
        }
        finish();
    }

    public boolean Q6() {
        return true;
    }

    public void R6(com.tencent.mm.storage.d3 d3Var) {
        if (d3Var == null || ((int) d3Var.f61774x2) == 0) {
            return;
        }
        String strK2 = d3Var.k2();
        List list = this.f170040e.M;
        if (list == null || ((ArrayList) list).size() <= 0) {
            return;
        }
        Iterator it = ((ArrayList) this.f170040e.M).iterator();
        while (it.hasNext()) {
            ((Orders.Commodity) it.next()).f169687u = strK2;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d2d;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Q6()) {
            this.f170040e = O6();
            this.f170041f = getInput().getString("key_trans_id");
            int i16 = getInput().getInt("key_pay_type", -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoUI", "mTransId %s", this.f170041f);
            String str = this.f170041f;
            if (str != null) {
                if (i16 == -1) {
                    M6(str);
                    return;
                } else {
                    N6(str, i16);
                    return;
                }
            }
            Orders orders = this.f170040e;
            if (orders != null) {
                P6(orders);
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Orders orders = this.f170040e;
        if (orders == null || com.tencent.mm.sdk.platformtools.x8.K0(orders.f169663u)) {
            return;
        }
        ((nt0.w6) nt0.x7.a()).e(this.f170040e.f169663u);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof jf4.f0) || i16 != 0 || i17 != 0) {
            return false;
        }
        Orders orders = ((jf4.f0) n1Var).f279686d;
        this.f170040e = orders;
        if (orders != null) {
            List list = orders.M;
            if (list != null && ((ArrayList) list).size() != 0) {
                Orders.Commodity commodity = (Orders.Commodity) ((ArrayList) this.f170040e.M).get(0);
                this.f170041f = commodity.f169684r;
                commodity.toString();
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(commodity.f169687u, true);
                if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                    ((nt0.w6) nt0.x7.a()).a(commodity.f169687u, "", this.f170042g);
                } else {
                    R6(d3VarN);
                }
            }
            P6(this.f170040e);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOrderInfoUI", "cannot get orders", null);
            tw4.e1.m(getContext(), R.string.ks_, 0, new b7(this));
        }
        return true;
    }
}
