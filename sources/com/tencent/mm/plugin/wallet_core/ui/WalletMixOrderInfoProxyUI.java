package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import dl.r10;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class WalletMixOrderInfoProxyUI extends WalletOrderInfoNewUI {
    public Orders W1;
    public String X1 = null;

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public Orders O6() {
        return this.W1;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI
    public void V6() {
        Iterator it = ((HashSet) this.f169991m).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.wallet_core.model.a1(str));
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X1)) {
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            Intent intent = new Intent();
            intent.putExtra("intent_pay_end", true);
            intent.putExtra("is_jsapi_close_page", this.W1.Y);
            r10 r10Var = walletPayResultEvent.f52306g;
            r10Var.f213969a = intent;
            r10Var.f213972d = this.X1;
            r10Var.f213971c = -1;
            r10Var.f213974f = 1;
            walletPayResultEvent.e();
        }
        setResult(-1);
        finish();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI
    public void Y6() {
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI, com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.W1 = (Orders) getIntent().getParcelableExtra("key_orders");
        this.X1 = getIntent().getStringExtra("prepayId");
        super.onCreate(bundle);
    }
}
