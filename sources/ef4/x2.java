package ef4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221119d;

    public x2(WeCoinRechargeView weCoinRechargeView) {
        this.f221119d = weCoinRechargeView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221119d;
        weCoinRechargeView.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) weCoinRechargeView, 1, true);
        i1Var.q(weCoinRechargeView.getString(R.string.l95), 17, 0);
        i1Var.f198461i = new a3(weCoinRechargeView);
        i1Var.f198465o = new b3(weCoinRechargeView);
        i1Var.e(false);
        i1Var.f198469q = new e3(weCoinRechargeView, weCoinRechargeView);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
