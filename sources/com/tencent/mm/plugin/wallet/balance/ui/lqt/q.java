package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletKnowLqtFullScreenVideoUI f168311d;

    public q(WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI) {
        this.f168311d = walletKnowLqtFullScreenVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletKnowLqtFullScreenVideoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI = this.f168311d;
        l lVar = walletKnowLqtFullScreenVideoUI.f167891e;
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.getPlayerState()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletKnowLqtFullScreenVideoUIUI", "click play controller, state: " + numValueOf, null);
        if ((numValueOf != null && numValueOf.intValue() == 7) || (numValueOf != null && numValueOf.intValue() == 1)) {
            l lVar2 = walletKnowLqtFullScreenVideoUI.f167891e;
            if (lVar2 != null) {
                MMVideoFrameLayout.r(lVar2, null, 0L, 1, null);
            }
            ImageView imageView = walletKnowLqtFullScreenVideoUI.f167894h;
            if (imageView != null) {
                imageView.setImageDrawable(walletKnowLqtFullScreenVideoUI.getResources().getDrawable(R.drawable.f38658ah5));
            }
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            l lVar3 = walletKnowLqtFullScreenVideoUI.f167891e;
            if (lVar3 != null) {
                MMVideoFrameLayout.r(lVar3, null, 0L, 3, null);
            }
            ImageView imageView2 = walletKnowLqtFullScreenVideoUI.f167894h;
            if (imageView2 != null) {
                imageView2.setImageDrawable(walletKnowLqtFullScreenVideoUI.getResources().getDrawable(R.drawable.f38658ah5));
            }
        } else {
            try {
                l lVar4 = walletKnowLqtFullScreenVideoUI.f167891e;
                if (lVar4 != null) {
                    lVar4.q();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletKnowLqtFullScreenVideoUIUI", "pause has exception" + e16, null);
            }
            ImageView imageView3 = walletKnowLqtFullScreenVideoUI.f167894h;
            if (imageView3 != null) {
                imageView3.setImageDrawable(walletKnowLqtFullScreenVideoUI.getResources().getDrawable(R.drawable.ah6));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletKnowLqtFullScreenVideoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
