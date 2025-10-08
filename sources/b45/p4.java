package b45;

import android.view.MenuItem;
import com.tencent.mm.ui.transmit.SelectNoSupportUI;

/* loaded from: classes.dex */
public class p4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectNoSupportUI f12263d;

    public p4(SelectNoSupportUI selectNoSupportUI) {
        this.f12263d = selectNoSupportUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectNoSupportUI selectNoSupportUI = this.f12263d;
        selectNoSupportUI.hideVKB();
        selectNoSupportUI.finish();
        return true;
    }
}
