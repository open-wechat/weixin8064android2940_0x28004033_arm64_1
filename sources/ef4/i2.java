package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import java.util.ArrayList;
import java.util.Objects;
import wq4.j75;

/* loaded from: classes6.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221004d;

    /* renamed from: e */
    public final /* synthetic */ j75 f221005e;

    public i2(WeCoinIncomeDetailView weCoinIncomeDetailView, j75 j75Var) {
        this.f221004d = weCoinIncomeDetailView;
        this.f221005e = j75Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$updateClickButtonEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221004d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        sVar.D3(2);
        j75 j75Var = this.f221005e;
        if (j75Var == null || j75Var.f402158i != 1) {
            weCoinIncomeDetailView.M6();
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$updateClickButtonEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        df4.s sVar2 = weCoinIncomeDetailView.f169160t;
        if (sVar2 == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        sVar2.D3(11);
        Objects.toString(j75Var);
        kotlinx.coroutines.l.d(us4.m.b(weCoinIncomeDetailView), null, null, new d2(weCoinIncomeDetailView, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$updateClickButtonEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
