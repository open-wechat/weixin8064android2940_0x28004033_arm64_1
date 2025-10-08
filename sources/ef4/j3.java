package ef4;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221016d;

    public j3(WeCoinRechargeView weCoinRechargeView) {
        this.f221016d = weCoinRechargeView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateRechargeButtonState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long j16 = ff4.h.f228729a;
        boolean z17 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 < 600) {
            z16 = true;
        } else {
            ff4.h.f228729a = SystemClock.elapsedRealtime();
            z16 = false;
        }
        if (!z16) {
            WeCoinRechargeView weCoinRechargeView = this.f221016d;
            df4.n0 n0Var = weCoinRechargeView.f169168e;
            if (n0Var == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            n0Var.B3(4);
            WeCoinRechargeView.K6(weCoinRechargeView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView$updateRechargeButtonState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
