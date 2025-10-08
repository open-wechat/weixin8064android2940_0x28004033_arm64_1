package eg4;

import com.tencent.mm.autogen.events.PayAuthNativeEvent;
import com.tencent.mm.plugin.wallet_index.model.WalletGetA8KeyRedirectListener;

/* loaded from: classes9.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PayAuthNativeEvent f221225d;

    public u(WalletGetA8KeyRedirectListener walletGetA8KeyRedirectListener, PayAuthNativeEvent payAuthNativeEvent) {
        this.f221225d = payAuthNativeEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f221225d.f181874d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
