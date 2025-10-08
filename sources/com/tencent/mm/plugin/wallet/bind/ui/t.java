package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.l f168625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168626e;

    public t(WalletBankcardManageUI walletBankcardManageUI, rf4.l lVar) {
        this.f168626e = walletBankcardManageUI;
        this.f168625d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rf4.l lVar = this.f168625d;
        if (!x8.K0(lVar.f345060b)) {
            r1.a0(this.f168626e.getContext(), lVar.f345060b, false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 6);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
