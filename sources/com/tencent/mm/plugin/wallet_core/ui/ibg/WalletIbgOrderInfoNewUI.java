package com.tencent.mm.plugin.wallet_core.ui.ibg;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.a1;
import dl.zh;
import rg0.j1;

/* loaded from: classes10.dex */
public class WalletIbgOrderInfoNewUI extends WalletOrderInfoNewUI {
    public Orders W1;

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public Orders O6() {
        return this.W1;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI
    public void V6() {
        m2.j("MicroMsg.WalletIbgOrderInfoNewUI", "hy: result is not set manly. set to OK", null);
        for (String str : this.f169991m) {
            if (!x8.K0(str)) {
                j1.i();
                j1.n().f345592b.g(new a1(str));
            }
        }
        setResult(-1);
        finish();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI
    public void Y6() {
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI, com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.W1 = WalletIbgOrderInfoUI.f170310o;
        super.onCreate(bundle);
        JsapiResultEvent jsapiResultEvent = new JsapiResultEvent();
        zh zhVar = jsapiResultEvent.f51796g;
        zhVar.f214742a = 25;
        zhVar.f214743b = -1;
        zhVar.f214744c = new Intent();
        jsapiResultEvent.e();
    }
}
