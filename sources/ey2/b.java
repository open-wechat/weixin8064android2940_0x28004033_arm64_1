package ey2;

import android.view.MenuItem;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardBackUI;

/* loaded from: classes4.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayCardBackUI f224517d;

    public b(HoneyPayCardBackUI honeyPayCardBackUI) {
        this.f224517d = honeyPayCardBackUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        HoneyPayCardBackUI honeyPayCardBackUI = this.f224517d;
        honeyPayCardBackUI.hideVKB();
        honeyPayCardBackUI.hideTenpayKB();
        honeyPayCardBackUI.finish();
        return false;
    }
}
