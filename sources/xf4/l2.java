package xf4;

import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WcPayMoneyLoadingView f423088d;

    public l2(WcPayMoneyLoadingView wcPayMoneyLoadingView) {
        this.f423088d = wcPayMoneyLoadingView;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.WcPayMoneyLoadingView", "show loading pb", null);
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.f423088d;
        wcPayMoneyLoadingView.f170719e.setVisibility(0);
        wcPayMoneyLoadingView.f170722h = true;
    }
}
