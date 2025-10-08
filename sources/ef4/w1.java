package ef4;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.e20;

/* loaded from: classes6.dex */
public final class w1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221113d;

    public w1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221113d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        e20 e20Var = (e20) obj;
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221113d;
        LinearLayout linearLayout = weCoinIncomeDetailView.f169157q;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("mIncomeBalanceLL");
            throw null;
        }
        linearLayout.setVisibility(8);
        if (e20Var != null) {
            String str = e20Var.f397851d;
            boolean z16 = true;
            if (str == null || str.length() == 0) {
                return;
            }
            df4.s sVar = weCoinIncomeDetailView.f169160t;
            if (sVar == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            sVar.D3(8);
            LinearLayout linearLayout2 = weCoinIncomeDetailView.f169157q;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("mIncomeBalanceLL");
                throw null;
            }
            linearLayout2.setVisibility(0);
            LinearLayout linearLayout3 = weCoinIncomeDetailView.f169157q;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.o.o("mIncomeBalanceLL");
                throw null;
            }
            ((TextView) linearLayout3.findViewById(R.id.pke)).setText(e20Var.f397851d);
            LinearLayout linearLayout4 = weCoinIncomeDetailView.f169157q;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.o.o("mIncomeBalanceLL");
                throw null;
            }
            WeImageView weImageView = (WeImageView) linearLayout4.findViewById(R.id.pkd);
            String str2 = e20Var.f397852e;
            if (str2 != null && str2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                weImageView.setVisibility(8);
                return;
            }
            weImageView.setVisibility(0);
            LinearLayout linearLayout5 = weCoinIncomeDetailView.f169157q;
            if (linearLayout5 != null) {
                linearLayout5.setOnClickListener(new k2(weCoinIncomeDetailView, e20Var));
            } else {
                kotlin.jvm.internal.o.o("mIncomeBalanceLL");
                throw null;
            }
        }
    }
}
