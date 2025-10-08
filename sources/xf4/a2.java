package xf4;

import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;

/* loaded from: classes10.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423017d;

    public a2(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423017d = walletSuccPageAwardWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletSuccPageAwardWidget.c(this.f423017d);
    }
}
