package ef4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f220985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f220986e;

    public h3(WeCoinRechargeView weCoinRechargeView, String str) {
        this.f220985d = weCoinRechargeView;
        this.f220986e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateFaqView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinRechargeView weCoinRechargeView = this.f220985d;
        df4.n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(5);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f220986e);
        intent.putExtra("showShare", false);
        intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
        com.tencent.mm.wallet_core.ui.r1.W(weCoinRechargeView.getContext(), intent);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateFaqView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
