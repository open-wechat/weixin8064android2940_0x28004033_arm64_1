package ef4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class v2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221109d;

    public v2(WeCoinRechargeView weCoinRechargeView) {
        this.f221109d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221109d;
        View viewFindViewById = weCoinRechargeView.findViewById(R.id.j7s);
        LinearLayout linearLayout = (LinearLayout) weCoinRechargeView.findViewById(R.id.pk7);
        TextView textView = (TextView) weCoinRechargeView.findViewById(R.id.pk8);
        if (zBooleanValue && (!wk5.i0.n("CN", rg0.j1.u().d().u(274436, "CN"), true))) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateCloseAuthBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateCloseAuthBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(0);
            textView.setVisibility(0);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateCloseAuthBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateCloseAuthBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        linearLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
