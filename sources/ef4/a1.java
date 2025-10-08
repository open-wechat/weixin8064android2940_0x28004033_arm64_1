package ef4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public final class a1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220894d;

    public a1(WeCoinEncashView weCoinEncashView) {
        this.f220894d = weCoinEncashView;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeCoinEncashView weCoinEncashView = this.f220894d;
        df4.n nVar = weCoinEncashView.f169138m;
        if (nVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        nVar.C3(20);
        ((WalletBaseUI) weCoinEncashView).mPayResultType = 4;
        if (!weCoinEncashView.needConfirmFinish()) {
            weCoinEncashView.finish();
            return true;
        }
        weCoinEncashView.hideVKB();
        weCoinEncashView.showDialog(1000);
        return true;
    }
}
