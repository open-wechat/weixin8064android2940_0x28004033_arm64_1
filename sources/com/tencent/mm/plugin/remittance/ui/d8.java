package com.tencent.mm.plugin.remittance.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import dl.i10;

/* loaded from: classes10.dex */
public class d8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetBulletinEvent f148363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceUI f148364e;

    public d8(RemittanceUI remittanceUI, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f148364e = remittanceUI;
        this.f148363d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletGetBulletinEvent walletGetBulletinEvent = this.f148363d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "no bulletin data", null);
            return;
        }
        TextView textView = (TextView) this.f148364e.findViewById(R.id.af7);
        i10 i10Var = walletGetBulletinEvent.f52297h;
        com.tencent.mm.wallet_core.ui.r1.u0(null, textView, i10Var.f213115a, i10Var.f213116b, i10Var.f213117c);
    }
}
