package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class z implements f {

    /* renamed from: a */
    public final /* synthetic */ WalletIapUI f171194a;

    public z(WalletIapUI walletIapUI) {
        this.f171194a = walletIapUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.f
    public void a(eg4.f fVar, dg4.e eVar) {
        m2.j("MicroMsg.WalletIapUI", "Consume finished: " + fVar + ", purchase: " + eVar, null);
        boolean zC = fVar.c();
        WalletIapUI walletIapUI = this.f171194a;
        if (zC) {
            walletIapUI.f171066g = 1002;
            m2.j("MicroMsg.WalletIapUI", "back to preview UI, reason: consume Fail ! ", null);
        } else {
            walletIapUI.f171066g = 1000;
            m2.j("MicroMsg.WalletIapUI", "back to preview UI, reason: consume Success ! ", null);
        }
        Intent intent = new Intent();
        intent.putExtra("key_err_code", fVar.f221201a);
        intent.putExtra("key_err_msg", fVar.f221202b);
        intent.putStringArrayListExtra("key_response_product_ids", walletIapUI.f171070n.f171115a);
        intent.putStringArrayListExtra("key_response_series_ids", walletIapUI.f171070n.f171116b);
        intent.putExtra("key_launch_ts", c.f171102m);
        walletIapUI.setResult(-1, intent);
        walletIapUI.finish();
    }
}
