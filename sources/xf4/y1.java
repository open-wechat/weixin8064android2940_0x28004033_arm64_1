package xf4;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;

/* loaded from: classes7.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423198d;

    public y1(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423198d = walletSuccPageAwardWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletSuccPageAwardWidget walletSuccPageAwardWidget = this.f423198d;
        if (walletSuccPageAwardWidget.f170706o.getHeight() != walletSuccPageAwardWidget.getHeight()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) walletSuccPageAwardWidget.f170706o.getLayoutParams();
            layoutParams.width = walletSuccPageAwardWidget.f170702h.getWidth();
            layoutParams.height = walletSuccPageAwardWidget.f170702h.getHeight() - is4.a.b(walletSuccPageAwardWidget.getContext(), 2);
            layoutParams.topMargin = is4.a.b(walletSuccPageAwardWidget.getContext(), 1);
            layoutParams.bottomMargin = is4.a.b(walletSuccPageAwardWidget.getContext(), 1);
            walletSuccPageAwardWidget.f170706o.setLayoutParams(layoutParams);
        }
    }
}
