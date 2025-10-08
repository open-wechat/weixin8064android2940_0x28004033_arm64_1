package com.tencent.mm.plugin.mall.ui;

import android.widget.TextView;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i10;

/* loaded from: classes10.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetBulletinEvent f139590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139591e;

    public e1(MallIndexUI mallIndexUI, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f139591e = mallIndexUI;
        this.f139590d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletGetBulletinEvent walletGetBulletinEvent = this.f139590d;
        if (x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
            return;
        }
        TextView textView = this.f139591e.f139472h;
        i10 i10Var = walletGetBulletinEvent.f52297h;
        com.tencent.mm.wallet_core.ui.r1.u0(null, textView, i10Var.f213115a, i10Var.f213116b, i10Var.f213117c);
    }
}
