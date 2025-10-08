package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.l f168627d;

    public u(WalletBankcardManageUI walletBankcardManageUI, rf4.l lVar) {
        this.f168627d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        rf4.l lVar = this.f168627d;
        String str = lVar.f345061c;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = lVar.f345062d;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = 1071;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 6);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
