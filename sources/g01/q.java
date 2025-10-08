package g01;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;

/* loaded from: classes10.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MySafeDeviceListUI f234548d;

    public q(MySafeDeviceListUI mySafeDeviceListUI) {
        this.f234548d = mySafeDeviceListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f234548d.finish();
        return true;
    }
}
