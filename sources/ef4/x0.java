package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class x0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221117d;

    public x0(WeCoinEncashView weCoinEncashView) {
        this.f221117d = weCoinEncashView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        WeakReference weakReference = WeCoinEncashView.f169132w;
        WeCoinEncashView weCoinEncashView = this.f221117d;
        weCoinEncashView.getClass();
        if (bool != null) {
            if (bool.booleanValue()) {
                weCoinEncashView.showLoading(true);
            } else {
                weCoinEncashView.hideLoading();
            }
        }
    }
}
