package vf4;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381443d;

    public l(WcPayCashierDialog wcPayCashierDialog) {
        this.f381443d = wcPayCashierDialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        WcPayCashierDialog wcPayCashierDialog = this.f381443d;
        wcPayCashierDialog.f170179q.sendAccessibilityEvent(128);
        ImageView imageView = wcPayCashierDialog.f170169e;
        if (imageView != null) {
            imageView.setContentDescription(wcPayCashierDialog.getContext().getString(R.string.b9a));
        }
    }
}
