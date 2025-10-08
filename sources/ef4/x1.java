package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;

/* loaded from: classes6.dex */
public final class x1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221118d;

    public x1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221118d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = WeCoinIncomeDetailView.F;
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221118d;
        weCoinIncomeDetailView.getClass();
        if (bool == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(weCoinIncomeDetailView.getContext(), weCoinIncomeDetailView.getContext().getString(R.string.ggc), false, 3, null);
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = weCoinIncomeDetailView.f169161u;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        weCoinIncomeDetailView.f169161u = r3VarG;
    }
}
