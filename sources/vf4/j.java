package vf4;

import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WcPayCashierDetailItemLayout f381436d;

    public j(WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout) {
        this.f381436d = wcPayCashierDetailItemLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout = this.f381436d;
        int width = wcPayCashierDetailItemLayout.f170159d.getWidth();
        if (wcPayCashierDetailItemLayout.f170160e.getVisibility() != 8) {
            width += WcPayCashierDetailItemLayout.f170157i;
        }
        if (wcPayCashierDetailItemLayout.f170162g.getVisibility() != 8) {
            width += WcPayCashierDetailItemLayout.f170158m;
        }
        wcPayCashierDetailItemLayout.f170161f.setMaxWidth(WcPayCashierDetailItemLayout.f170156h - width);
    }
}
