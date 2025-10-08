package ef4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import java.util.ArrayList;
import wq4.e20;

/* loaded from: classes6.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinIncomeDetailView f221021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e20 f221022e;

    public k2(WeCoinIncomeDetailView weCoinIncomeDetailView, e20 e20Var) {
        this.f221021d = weCoinIncomeDetailView;
        this.f221022e = e20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$updateTopBannerView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221021d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        sVar.D3(9);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f221022e.f397852e);
        com.tencent.mm.wallet_core.ui.r1.W(weCoinIncomeDetailView, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$updateTopBannerView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
