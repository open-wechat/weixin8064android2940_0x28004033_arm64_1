package sc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;

/* loaded from: classes4.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354675d;

    public e(AppBrandPrivacyManagePage appBrandPrivacyManagePage) {
        this.f354675d = appBrandPrivacyManagePage;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f354675d.finish();
        return true;
    }
}
