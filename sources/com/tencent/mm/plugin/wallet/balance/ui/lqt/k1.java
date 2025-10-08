package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class k1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168214d;

    public k1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168214d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168214d;
        Intent intent = new Intent(walletLqtDetailUI.getContext(), (Class<?>) WalletKnowLqtFullScreenVideoUI.class);
        intent.putExtra("videoUrl", walletLqtDetailUI.f167923g.R.f395775i.f405306e);
        walletLqtDetailUI.startActivityForResult(intent);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
