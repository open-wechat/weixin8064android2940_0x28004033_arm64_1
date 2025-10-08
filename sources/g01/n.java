package g01;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import com.tencent.mm.plugin.account.security.ui.SafeDeviceListPreference;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MySafeDeviceListUI f234544d;

    public n(MySafeDeviceListUI mySafeDeviceListUI) {
        this.f234544d = mySafeDeviceListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MySafeDeviceListUI mySafeDeviceListUI = this.f234544d;
        List list = mySafeDeviceListUI.f68968g;
        if (list != null && ((LinkedList) list).size() > 0) {
            mySafeDeviceListUI.f68967f = ~mySafeDeviceListUI.f68967f;
            for (SafeDeviceListPreference safeDeviceListPreference : mySafeDeviceListUI.f68968g) {
                safeDeviceListPreference.M = mySafeDeviceListUI.f68967f;
                safeDeviceListPreference.T();
            }
            ((com.tencent.mm.ui.base.preference.h0) mySafeDeviceListUI.f68966e).notifyDataSetChanged();
        }
        int i16 = mySafeDeviceListUI.f68967f;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = mySafeDeviceListUI.f68976r;
        if (i16 == 1) {
            mySafeDeviceListUI.addTextOptionMenu(0, mySafeDeviceListUI.getString(R.string.f46412v5), onMenuItemClickListener);
        } else {
            mySafeDeviceListUI.addTextOptionMenu(0, mySafeDeviceListUI.getString(R.string.i7q), onMenuItemClickListener);
        }
        return true;
    }
}
