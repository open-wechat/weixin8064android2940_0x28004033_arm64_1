package ef4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;

/* loaded from: classes6.dex */
public final class u1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221103d;

    public u1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221103d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = WeCoinIncomeDetailView.F;
        AppCompatActivity context = this.f221103d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ff4.h.e(context, (df4.a) obj, null);
    }
}
