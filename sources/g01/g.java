package g01;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;

/* loaded from: classes10.dex */
public final class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234530d;

    public g(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        this.f234530d = mySafeDeviceDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f234530d.finish();
        return true;
    }
}
