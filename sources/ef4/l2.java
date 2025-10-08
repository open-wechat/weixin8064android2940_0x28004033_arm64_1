package ef4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.fx3;
import wq4.hy6;

/* loaded from: classes4.dex */
public final class l2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221029d;

    public l2(WeCoinRechargeView weCoinRechargeView) {
        this.f221029d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        fx3 fx3Var;
        hy6 hy6Var = (hy6) obj;
        WeCoinRechargeView weCoinRechargeView = this.f221029d;
        if (hy6Var != null) {
            int i16 = WeCoinRechargeView.f169167x;
            weCoinRechargeView.getClass();
            fx3Var = hy6Var.f401173e;
        } else {
            fx3Var = null;
        }
        if (fx3Var == null) {
            View view = weCoinRechargeView.f169181u;
            if (view == null) {
                kotlin.jvm.internal.o.o("wecoin_subscription_list");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateSubscriptionListEntrance", "(Lcom/tencent/mm/protocal/protobuf/WecoinSubscriptionListEntrance;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateSubscriptionListEntrance", "(Lcom/tencent/mm/protocal/protobuf/WecoinSubscriptionListEntrance;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = weCoinRechargeView.f169181u;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("wecoin_subscription_list");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateSubscriptionListEntrance", "(Lcom/tencent/mm/protocal/protobuf/WecoinSubscriptionListEntrance;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateSubscriptionListEntrance", "(Lcom/tencent/mm/protocal/protobuf/WecoinSubscriptionListEntrance;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = weCoinRechargeView.f169182v;
        if (textView == null) {
            kotlin.jvm.internal.o.o("wecoin_subscription_list_title");
            throw null;
        }
        textView.setText(hy6Var.f401172d);
        View view3 = weCoinRechargeView.f169181u;
        if (view3 != null) {
            view3.setOnClickListener(new n3(hy6Var));
        } else {
            kotlin.jvm.internal.o.o("wecoin_subscription_list");
            throw null;
        }
    }
}
