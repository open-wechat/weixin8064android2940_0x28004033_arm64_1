package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinBalanceDetailView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinBalanceDetailView f221101d;

    public u(WeCoinBalanceDetailView weCoinBalanceDetailView) {
        this.f221101d = weCoinBalanceDetailView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView$updateData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WeCoinBalanceDetailView.f169123p;
        WeCoinBalanceDetailView weCoinBalanceDetailView = this.f221101d;
        weCoinBalanceDetailView.K6(22);
        weCoinBalanceDetailView.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView$updateData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
