package com.tencent.mm.plugin.wallet.balance.ui;

import android.widget.TextView;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i10;

/* loaded from: classes10.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetBulletinEvent f167881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167882e;

    public k0(WalletBalanceFetchUI walletBalanceFetchUI, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f167882e = walletBalanceFetchUI;
        this.f167881d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletGetBulletinEvent walletGetBulletinEvent = this.f167881d;
        i10 i10Var = walletGetBulletinEvent.f52297h;
        int i16 = i10Var.f213118d;
        WalletBalanceFetchUI walletBalanceFetchUI = this.f167882e;
        if (i16 == 2) {
            walletBalanceFetchUI.f167770v.setBannerData(i10Var.f213119e);
        } else {
            if (x8.K0(i10Var.f213115a)) {
                m2.j("MicroMsg.WalletBalanceFetchUI", "no bulletin data", null);
                return;
            }
            TextView textView = walletBalanceFetchUI.f167764p;
            i10 i10Var2 = walletGetBulletinEvent.f52297h;
            com.tencent.mm.wallet_core.ui.r1.u0(null, textView, i10Var2.f213115a, i10Var2.f213116b, i10Var2.f213117c);
        }
    }
}
