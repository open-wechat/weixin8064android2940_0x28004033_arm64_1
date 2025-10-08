package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f168212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(2);
        this.f168212d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        a delegate = this.f168212d.getDelegate();
        if (delegate != null) {
            WalletKnowLqtFullScreenVideoUI walletKnowLqtFullScreenVideoUI = (WalletKnowLqtFullScreenVideoUI) delegate;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletKnowLqtFullScreenVideoUIUI", "onProgressChange, currentMs: " + jLongValue + ", totalMs: " + jLongValue2, null);
            int i16 = (int) ((((double) jLongValue) / ((double) jLongValue2)) * ((double) 100));
            TextView textView = walletKnowLqtFullScreenVideoUI.f167895i;
            if (textView != null) {
                textView.setText(com.tencent.mm.wallet_core.ui.r1.r(walletKnowLqtFullScreenVideoUI.getContext().getString(R.string.fcw), jLongValue));
            }
            SeekBar seekBar = walletKnowLqtFullScreenVideoUI.f167893g;
            if (seekBar != null) {
                seekBar.setProgress(i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
