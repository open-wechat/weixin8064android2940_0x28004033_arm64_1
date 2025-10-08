package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBindCardResultUI f170546d;

    public q1(WalletBindCardResultUI walletBindCardResultUI) {
        this.f170546d = walletBindCardResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBindCardResultUI walletBindCardResultUI = this.f170546d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "click tiny app, userName: %s, path: %s, version: %s", walletBindCardResultUI.f169845h, walletBindCardResultUI.f169846i, Integer.valueOf(walletBindCardResultUI.f169847m));
        walletBindCardResultUI.M6(2);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str = walletBindCardResultUI.f169845h;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = walletBindCardResultUI.f169846i;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = 1034;
        jxVar.f213338c = 0;
        int i16 = walletBindCardResultUI.f169847m;
        if (i16 > 0) {
            jxVar.f213344i = i16;
        }
        startAppBrandUIFromOuterEvent.e();
        if (com.tencent.mm.sdk.platformtools.x8.K0(walletBindCardResultUI.f169842e.f169590s.f345142e) || walletBindCardResultUI.f169842e.f169588q.f345146a <= 0) {
            walletBindCardResultUI.C = false;
        } else {
            walletBindCardResultUI.C = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletBindCardResultUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
