package ef4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f220895d;

    public a2(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f220895d = weCoinIncomeDetailView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f220895d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        sVar.D3(1);
        String string = weCoinIncomeDetailView.getString(R.string.l9i);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = weCoinIncomeDetailView.getString(R.string.l9_);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        tw4.e1.D(weCoinIncomeDetailView.getContext(), string, "", string2, false, f2.f220969d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
