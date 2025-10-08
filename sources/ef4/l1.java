package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public final class l1 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f221028b;

    public l1(WeCoinEncashView weCoinEncashView, long j16) {
        this.f221027a = weCoinEncashView;
        this.f221028b = j16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) {
        WeCoinEncashView weCoinEncashView = this.f221027a;
        df4.n nVar = weCoinEncashView.f169138m;
        if (nVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        nVar.C3(4);
        WalletFormView walletFormView = weCoinEncashView.f169135g;
        if (walletFormView == null) {
            kotlin.jvm.internal.o.o("mInputMoneyText");
            throw null;
        }
        walletFormView.setText(com.tencent.mm.wallet_core.ui.r1.o(ff4.h.c(this.f221028b + "", "100", 2)));
        WalletFormView walletFormView2 = weCoinEncashView.f169135g;
        if (walletFormView2 == null) {
            kotlin.jvm.internal.o.o("mInputMoneyText");
            throw null;
        }
        walletFormView2.getContentEt().requestFocus();
        weCoinEncashView.showWcKb();
    }
}
