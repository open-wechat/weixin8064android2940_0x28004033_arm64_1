package xf4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletAwardShakeAnimView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletAwardShakeAnimView f423176d;

    public t(WalletAwardShakeAnimView walletAwardShakeAnimView) {
        this.f423176d = walletAwardShakeAnimView;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletAwardShakeAnimView walletAwardShakeAnimView = this.f423176d;
        m2.j("MicroMsg.WalletAwardShakeAnimView", "delayNotifyClick, isInvokeCallback: %s", Boolean.valueOf(walletAwardShakeAnimView.f170673i));
        if (walletAwardShakeAnimView.f170673i) {
            return;
        }
        if (x8.K0(walletAwardShakeAnimView.f170676o)) {
            walletAwardShakeAnimView.f170669e.setText(walletAwardShakeAnimView.getContext().getString(R.string.kzv));
        } else {
            walletAwardShakeAnimView.f170669e.setText(walletAwardShakeAnimView.f170676o);
        }
        int i16 = walletAwardShakeAnimView.f170677p;
        if (i16 != 0) {
            walletAwardShakeAnimView.f170669e.setTextColor(i16);
        }
    }
}
