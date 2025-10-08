package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import wq4.jy6;

/* loaded from: classes8.dex */
public final class k1 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jy6 f221019a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221020b;

    public k1(jy6 jy6Var, WeCoinEncashView weCoinEncashView) {
        this.f221019a = jy6Var;
        this.f221020b = weCoinEncashView;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) {
        String str = this.f221019a.f402751f;
        if (str != null) {
            com.tencent.mm.wallet_core.ui.r1.Y(this.f221020b, str, false);
        }
    }
}
