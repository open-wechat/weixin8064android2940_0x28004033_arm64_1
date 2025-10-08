package com.tencent.mm.plugin.offline.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i10;

/* loaded from: classes10.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetBulletinEvent f143841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143842e;

    public j1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f143842e = walletOfflineCoinPurseUI;
        this.f143841d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletGetBulletinEvent walletGetBulletinEvent = this.f143841d;
        if (x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "no bulletin data", null);
            return;
        }
        TextView textView = (TextView) this.f143842e.findViewById(R.id.af7);
        i10 i10Var = walletGetBulletinEvent.f52297h;
        com.tencent.mm.wallet_core.ui.r1.u0(null, textView, i10Var.f213115a, i10Var.f213116b, i10Var.f213117c);
    }
}
