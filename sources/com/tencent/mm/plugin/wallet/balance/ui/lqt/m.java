package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletKnowLqtFullScreenVideoUI f168247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI) {
        super(0);
        this.f168247d = walletKnowLqtFullScreenVideoUI;
    }

    @Override // di5.a
    public Object invoke() {
        WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI = this.f168247d;
        l lVar = walletKnowLqtFullScreenVideoUI.f167891e;
        if (lVar != null) {
            lVar.t();
        }
        ImageView imageView = walletKnowLqtFullScreenVideoUI.f167894h;
        if (imageView != null) {
            imageView.setImageDrawable(walletKnowLqtFullScreenVideoUI.getResources().getDrawable(R.drawable.ah6));
        }
        return oh5.f0.f319900a;
    }
}
