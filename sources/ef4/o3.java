package ef4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;
import wq4.e20;

/* loaded from: classes6.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f221046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e20 f221047e;

    public o3(WeCoinRechargeView weCoinRechargeView, e20 e20Var) {
        this.f221046d = weCoinRechargeView;
        this.f221047e = e20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateTopBannerView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinRechargeView weCoinRechargeView = this.f221046d;
        df4.n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(3);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f221047e.f397852e);
        com.tencent.mm.wallet_core.ui.r1.W(weCoinRechargeView, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateTopBannerView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
