package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindMobileStatusUI;

/* loaded from: classes7.dex */
public class g2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileStatusUI f341020d;

    public g2(BindMobileStatusUI bindMobileStatusUI) {
        this.f341020d = bindMobileStatusUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = BindMobileStatusUI.A;
        this.f341020d.N6(1);
        return false;
    }
}
