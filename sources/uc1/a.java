package uc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.privacy.use_record.AppBrandPrivacyUseRecordPage;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandPrivacyUseRecordPage f372014d;

    public a(AppBrandPrivacyUseRecordPage appBrandPrivacyUseRecordPage) {
        this.f372014d = appBrandPrivacyUseRecordPage;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f372014d.finish();
        return true;
    }
}
