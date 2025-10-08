package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;

/* loaded from: classes7.dex */
public class n2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileUI f341077d;

    public n2(BindMobileUI bindMobileUI) {
        this.f341077d = bindMobileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = BindMobileUI.C;
        this.f341077d.N6(1);
        return true;
    }
}
