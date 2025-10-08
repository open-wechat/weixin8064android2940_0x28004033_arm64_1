package ef4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class i3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f221006d;

    public i3(WeCoinRechargeView weCoinRechargeView) {
        this.f221006d = weCoinRechargeView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateIncomeBalance$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinRechargeView weCoinRechargeView = this.f221006d;
        df4.n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(7);
        Intent intent = new Intent(weCoinRechargeView.getContext(), (Class<?>) WeCoinIncomeDetailView.class);
        intent.putExtra("wecoin_enter_encash_business_kv_data", new WecoinEncashKVData(2, "", ""));
        WeCoinRechargeView weCoinRechargeView2 = this.f221006d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(weCoinRechargeView2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateIncomeBalance$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        weCoinRechargeView2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(weCoinRechargeView2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateIncomeBalance$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateIncomeBalance$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
