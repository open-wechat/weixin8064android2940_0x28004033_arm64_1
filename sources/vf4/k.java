package vf4;

import android.text.Layout;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDetailItemLayout f381441d;

    public k(WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout) {
        this.f381441d = wcPayCashierDetailItemLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout = this.f381441d;
        Layout layout = wcPayCashierDetailItemLayout.f170161f.getLayout();
        if (layout == null || layout.getLineCount() <= 1) {
            return;
        }
        wcPayCashierDetailItemLayout.f170161f.setMaxWidth((int) layout.getLineWidth(0));
    }
}
