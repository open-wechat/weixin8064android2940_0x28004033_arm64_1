package wd3;

import android.view.MenuItem;
import com.tencent.mm.plugin.order.ui.MallOrderTransactionInfoUI;

/* loaded from: classes10.dex */
public class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderTransactionInfoUI f391259d;

    public y(MallOrderTransactionInfoUI mallOrderTransactionInfoUI) {
        this.f391259d = mallOrderTransactionInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f391259d.finish();
        return false;
    }
}
