package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;

/* loaded from: classes10.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221092d;

    public s0(WeCoinEncashView weCoinEncashView) {
        this.f221092d = weCoinEncashView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f221092d.showNormalStWcKb();
    }
}
