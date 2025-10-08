package tc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;

/* loaded from: classes4.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserInfoRevokePage f363489d;

    public c(AppBrandUserInfoRevokePage appBrandUserInfoRevokePage) {
        this.f363489d = appBrandUserInfoRevokePage;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f363489d.finish();
        return true;
    }
}
