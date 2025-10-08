package ef4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f220975d;

    public g2(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f220975d = weCoinIncomeDetailView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$showPendingBalance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f220975d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        String str = (String) sVar.f211048e.getValue();
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            intent.putExtra("showShare", false);
            intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(weCoinIncomeDetailView.getContext(), intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$showPendingBalance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
