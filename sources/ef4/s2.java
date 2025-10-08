package ef4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class s2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221094d;

    public s2(WeCoinRechargeView weCoinRechargeView) {
        this.f221094d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = WeCoinRechargeView.f169167x;
        AppCompatActivity context = this.f221094d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ff4.h.e(context, (df4.a) obj, null);
    }
}
