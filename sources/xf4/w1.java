package xf4;

import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;

/* loaded from: classes10.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423193d;

    public w1(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423193d = walletSuccPageAwardWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletSuccPageAwardWidget.c(this.f423193d);
    }
}
