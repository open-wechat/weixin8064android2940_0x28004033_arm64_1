package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletKnowLqtFullScreenVideoUI f168258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI) {
        super(0);
        this.f168258d = walletKnowLqtFullScreenVideoUI;
    }

    @Override // di5.a
    public Object invoke() {
        WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI = this.f168258d;
        l lVar = walletKnowLqtFullScreenVideoUI.f167891e;
        if (lVar != null) {
            long totalLength = lVar.getTotalLength();
            TextView textView = walletKnowLqtFullScreenVideoUI.f167896m;
            if (textView != null) {
                textView.setText(com.tencent.mm.wallet_core.ui.r1.r(walletKnowLqtFullScreenVideoUI.getContext().getString(R.string.fcw), totalLength));
            }
        }
        return oh5.f0.f319900a;
    }
}
