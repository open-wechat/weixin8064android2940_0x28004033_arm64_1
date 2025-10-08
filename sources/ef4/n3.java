package ef4;

import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.ArrayList;
import wq4.hy6;

/* loaded from: classes4.dex */
public final class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hy6 f221040d;

    public n3(hy6 hy6Var) {
        this.f221040d = hy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateSubscriptionListEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        hy6 hy6Var = this.f221040d;
        bundle.putString("appId", hy6Var.f401173e.f399471d);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, hy6Var.f401173e.f399473f);
        bundle.putString("query", hy6Var.f401173e.f399472e);
        bundle.putLong("timeout", 30000L);
        bundle.putBoolean("withDownloadLoading", true);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(com.tencent.mm.sdk.platformtools.a3.f181960a, bundle, true, true, new m3());
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateSubscriptionListEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
