package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.util.ArrayList;
import wq4.tb4;

/* loaded from: classes10.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168413d;

    public x0(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168413d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        tb4 tb4Var = this.f168413d.f167923g.f414920v;
        String str = tb4Var.f410660g;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = tb4Var.f410661h;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = 1061;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
