package com.tencent.mm.plugin.mall.ui;

import android.widget.TextView;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i10;
import wq4.fl4;

/* loaded from: classes10.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetBulletinEvent f139680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139681e;

    public o1(MallIndexUIv2 mallIndexUIv2, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f139681e = mallIndexUIv2;
        this.f139680d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        fl4 fl4Var;
        WalletGetBulletinEvent walletGetBulletinEvent = this.f139680d;
        i10 i10Var = walletGetBulletinEvent.f52297h;
        int i16 = i10Var.f213118d;
        MallIndexUIv2 mallIndexUIv2 = this.f139681e;
        if (i16 == 2 && (fl4Var = i10Var.f213119e) != null) {
            mallIndexUIv2.f139488i.setBannerData(fl4Var);
        } else {
            if (x8.K0(i10Var.f213115a)) {
                return;
            }
            TextView textView = mallIndexUIv2.f139487h;
            i10 i10Var2 = walletGetBulletinEvent.f52297h;
            com.tencent.mm.wallet_core.ui.r1.u0(null, textView, i10Var2.f213115a, i10Var2.f213116b, i10Var2.f213117c);
        }
    }
}
