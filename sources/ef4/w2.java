package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class w2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221114d;

    public w2(WeCoinRechargeView weCoinRechargeView) {
        this.f221114d = weCoinRechargeView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinRechargeView.L6(this.f221114d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
