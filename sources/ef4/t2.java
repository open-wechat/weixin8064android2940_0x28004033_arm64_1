package ef4;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.e20;

/* loaded from: classes6.dex */
public final class t2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221099d;

    public t2(WeCoinRechargeView weCoinRechargeView) {
        this.f221099d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        e20 e20Var = (e20) obj;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221099d;
        weCoinRechargeView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "bannerContent: [bannerContent] " + e20Var, null);
        View view = weCoinRechargeView.f169171h;
        if (view == null) {
            kotlin.jvm.internal.o.o("mBannerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateTopBannerView", "(Lcom/tencent/mm/protocal/protobuf/CoinBanner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateTopBannerView", "(Lcom/tencent/mm/protocal/protobuf/CoinBanner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (e20Var == null || TextUtils.isEmpty(e20Var.f397851d)) {
            return;
        }
        df4.n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(2);
        View view2 = weCoinRechargeView.f169171h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mBannerView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateTopBannerView", "(Lcom/tencent/mm/protocal/protobuf/CoinBanner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "updateTopBannerView", "(Lcom/tencent/mm/protocal/protobuf/CoinBanner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = weCoinRechargeView.f169171h;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("mBannerView");
            throw null;
        }
        ((TextView) view3.findViewById(R.id.pkj)).setText(e20Var.f397851d);
        View view4 = weCoinRechargeView.f169171h;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("mBannerView");
            throw null;
        }
        WeImageView weImageView = (WeImageView) view4.findViewById(R.id.pki);
        String str = e20Var.f397852e;
        if (str == null || str.length() == 0) {
            weImageView.setVisibility(8);
            return;
        }
        weImageView.setVisibility(0);
        View view5 = weCoinRechargeView.f169171h;
        if (view5 != null) {
            view5.setOnClickListener(new o3(weCoinRechargeView, e20Var));
        } else {
            kotlin.jvm.internal.o.o("mBannerView");
            throw null;
        }
    }
}
