package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.n1;
import com.tencent.mm.wallet_core.ui.b2;
import rg0.j1;

/* loaded from: classes10.dex */
public class y implements f {

    /* renamed from: a */
    public final /* synthetic */ WalletIapUI f171189a;

    public y(WalletIapUI walletIapUI) {
        this.f171189a = walletIapUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.f
    public void a(eg4.f fVar, dg4.e eVar) {
        m2.j("MicroMsg.WalletIapUI", "Pay Purchase finished: " + fVar + ", purchase: " + eVar, null);
        WalletIapUI walletIapUI = this.f171189a;
        if (walletIapUI.f171069m instanceof c) {
            m2.j("MicroMsg.WalletIapUI", "Pay Purchase finished mWallet is  GoogleWallet", null);
            if (eVar != null) {
                n1.c(eVar.f211210b, eVar.f211211c, eVar.f211217i, fVar.f221201a, fVar.f221202b);
            } else {
                c cVar = (c) walletIapUI.f171069m;
                n1.c(cVar.f171112j, cVar.f171111i, cVar.f171109g, fVar.f221201a, fVar.f221202b);
            }
        }
        boolean zC = fVar.c();
        int i16 = fVar.f221201a;
        if (zC) {
            StringBuilder sb6 = new StringBuilder("back to preview UI, reason: purchase finish , errCode: ");
            sb6.append(i16);
            sb6.append(" , errMsg: ");
            String str = fVar.f221202b;
            sb6.append(str);
            m2.j("MicroMsg.WalletIapUI", sb6.toString(), null);
            if (i16 == 1) {
                walletIapUI.f171066g = 1001;
            } else {
                walletIapUI.f171066g = 1002;
            }
            Intent intent = new Intent();
            intent.putExtra("key_err_code", i16);
            intent.putExtra("key_err_msg", str);
            intent.putExtra("key_launch_ts", c.f171102m);
            intent.putExtra("key_gw_error_code", 0);
            walletIapUI.setResult(-1, intent);
            walletIapUI.finish();
            return;
        }
        if (i16 == 104 || i16 == 100000002) {
            walletIapUI.f171065f = 3;
            m2.j("MicroMsg.WalletIapUI", "start to restore the purchase!", null);
            walletIapUI.f171069m.e(walletIapUI, false);
            return;
        }
        if (eVar == null) {
            walletIapUI.f171066g = 1002;
            Intent intent2 = new Intent();
            eg4.f fVarA = eg4.f.a(6);
            intent2.putExtra("key_err_code", fVarA.f221201a);
            intent2.putExtra("key_err_msg", fVarA.f221202b);
            intent2.putExtra("key_launch_ts", c.f171102m);
            intent2.putExtra("key_gw_error_code", 0);
            walletIapUI.setResult(-1, intent2);
            walletIapUI.finish();
            return;
        }
        m2.j("MicroMsg.WalletIapUI", "verify purchase! productId:" + eVar.f211211c + ",billNo:" + eVar.f211212d, null);
        j1.i();
        j1.n().f345592b.g(walletIapUI.f171070n.a(eVar, false));
        walletIapUI.f171065f = 2;
        m2.j("MicroMsg.WalletIapUI", "showLoadingDialog!", null);
        walletIapUI.f171071o = b2.d(walletIapUI, walletIapUI.getString(R.string.zq), true, new a0(walletIapUI));
    }
}
