package g01;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.security.ui.BindSafeDeviceUI;

/* loaded from: classes.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindSafeDeviceUI f234520d;

    public a(BindSafeDeviceUI bindSafeDeviceUI) {
        this.f234520d = bindSafeDeviceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f234520d.finish();
        return true;
    }
}
