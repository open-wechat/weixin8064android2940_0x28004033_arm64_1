package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168758d;

    public j0(WalletPayUI walletPayUI) {
        this.f168758d = walletPayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUI walletPayUI = this.f168758d;
        String str = walletPayUI.f168695e;
        boolean z16 = x8.f182599a;
        m2.j(str, "WalletPwdDialog event1 %s", c4.b(true));
        walletPayUI.f168703o = (FavorPayInfo) view.getTag();
        FavorPayInfo favorPayInfo = walletPayUI.f168703o;
        if (favorPayInfo != null) {
            favorPayInfo.f169639h = "";
        }
        walletPayUI.g7(false, 0, "");
        walletPayUI.L.dismiss();
        walletPayUI.f168699i = null;
        walletPayUI.L = null;
        walletPayUI.M = null;
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
