package ef4;

import android.content.Intent;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinBalanceDetailView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import wq4.lg0;

/* loaded from: classes10.dex */
public final class v0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221107d;

    public v0(WeCoinEncashView weCoinEncashView) {
        this.f221107d = weCoinEncashView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        lg0 lg0Var = (lg0) obj;
        WeakReference weakReference = WeCoinEncashView.f169132w;
        WeCoinEncashView weCoinEncashView = this.f221107d;
        weCoinEncashView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", "gotoWeCoinFetchResultUI, info " + lg0Var, null);
        if (lg0Var != null) {
            weCoinEncashView.finish();
            df4.n nVar = weCoinEncashView.f169138m;
            if (nVar == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            nVar.C3(21);
            Orders orders = new Orders();
            if (weCoinEncashView.f169138m == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            orders.f169646h = r4.f211020q;
            orders.f169649m = "CNY";
            orders.E = lg0Var.f404038d;
            orders.F = lg0Var.f404039e;
            Intent intent = new Intent(weCoinEncashView.getContext(), (Class<?>) WeCoinBalanceDetailView.class);
            intent.putExtra("key_orders", orders);
            df4.n nVar2 = weCoinEncashView.f169138m;
            if (nVar2 == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            intent.putExtra("wecoin_fetch_result_kv_data", nVar2.f211023t);
            df4.n nVar3 = weCoinEncashView.f169138m;
            if (nVar3 == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            intent.putExtra("WECOIN_FETCH_RESULT_BIZ_TYPE", nVar3.f211012f);
            intent.putExtra("WECOIN_ENCASH_RESULT_PAGE_INFO", lg0Var.toByteArray());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(weCoinEncashView, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView", "gotoWeCoinFetchResultUI", "(Lcom/tencent/mm/protocal/protobuf/EncashResultPageInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            weCoinEncashView.startActivity((Intent) arrayList.get(0));
            ie0.a.f(weCoinEncashView, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView", "gotoWeCoinFetchResultUI", "(Lcom/tencent/mm/protocal/protobuf/EncashResultPageInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        m1 m1Var = (m1) WeCoinEncashView.f169132w.get();
        if (m1Var != null) {
        }
    }
}
