package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class w5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ye4.d f168406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168407e;

    public w5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, ye4.d dVar) {
        this.f168407e = walletLqtSaveFetchUI;
        this.f168406d = dVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ye4.d dVar = this.f168406d;
        if (dVar == null) {
            return;
        }
        dVar.c();
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168407e;
        int i17 = walletLqtSaveFetchUI.T;
        boolean z16 = true;
        if (i17 == 1 || i17 == 2) {
            walletLqtSaveFetchUI.getClass();
            Bundle bundle = new Bundle();
            PayInfo payInfo = (PayInfo) walletLqtSaveFetchUI.getInput().get("key_pay_info");
            if (payInfo == null) {
                payInfo = new PayInfo();
                payInfo.f181654m = "";
                if (walletLqtSaveFetchUI.T == 1) {
                    if (walletLqtSaveFetchUI.f168038p0 == 0) {
                        payInfo.f181649e = 45;
                    } else {
                        payInfo.f181649e = 52;
                    }
                } else if (walletLqtSaveFetchUI.f168038p0 == 0) {
                    payInfo.f181649e = 51;
                } else {
                    payInfo.f181649e = 53;
                }
            }
            bundle.putParcelable("key_pay_info", payInfo);
            if (walletLqtSaveFetchUI.T == 1) {
                if (walletLqtSaveFetchUI.f168038p0 == 0) {
                    bundle.putInt("key_scene", 45);
                } else {
                    bundle.putInt("key_scene", 52);
                }
                bundle.putInt("key_bind_scene", 16);
            } else {
                if (walletLqtSaveFetchUI.f168038p0 == 0) {
                    bundle.putInt("key_scene", 51);
                } else {
                    bundle.putInt("key_scene", 53);
                }
                bundle.putInt("key_bind_scene", 17);
            }
            bundle.putBoolean("key_need_bind_response", true);
            bundle.putInt("key_req_bind_scene", 0);
            bundle.putBoolean("key_is_bind_bankcard", true);
            if (com.tencent.mm.wallet_core.b.a().b()) {
                walletLqtSaveFetchUI.K1.alive();
                com.tencent.mm.wallet_core.model.n1.d(6, bundle.getInt("key_bind_scene"));
                com.tencent.mm.wallet_core.model.i1.b(bundle.getInt("key_bind_scene"));
                ((mq4.p) bv4.n0.c(mq4.p.class)).startBindCardUseCase(walletLqtSaveFetchUI, bundle);
            } else {
                z16 = false;
            }
            if (z16) {
                return;
            }
            com.tencent.mm.wallet_core.a.j(walletLqtSaveFetchUI, e.class, bundle, new a6(walletLqtSaveFetchUI));
        }
    }
}
