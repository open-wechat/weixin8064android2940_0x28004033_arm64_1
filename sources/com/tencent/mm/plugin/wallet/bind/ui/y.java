package com.tencent.mm.plugin.wallet.bind.ui;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.n1;

/* loaded from: classes10.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f168630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168631e;

    public y(WalletBankcardManageUI walletBankcardManageUI, Bundle bundle) {
        this.f168631e = walletBankcardManageUI;
        this.f168630d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = this.f168630d;
        bundle.putInt("key_bind_scene", 15);
        bundle.putBoolean("key_bind_show_change_card", true);
        boolean zB = com.tencent.mm.wallet_core.b.a().b();
        WalletBankcardManageUI walletBankcardManageUI = this.f168631e;
        if (!zB) {
            com.tencent.mm.wallet_core.a.j(walletBankcardManageUI, hf4.j.class, bundle, null);
            return;
        }
        walletBankcardManageUI.f168548y.alive();
        walletBankcardManageUI.getClass();
        if (bundle != null) {
            n1.d(6, bundle.getInt("key_bind_scene"));
            i1.b(bundle.getInt("key_bind_scene"));
        } else {
            n1.d(6, 0);
            i1.b(0);
        }
        ((mq4.p) n0.c(mq4.p.class)).startBindCardUseCase(walletBankcardManageUI, bundle);
    }
}
