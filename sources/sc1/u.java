package sc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.LuggagePrivacyManageUI;

/* loaded from: classes4.dex */
public final class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuggagePrivacyManageUI f354730d;

    public u(LuggagePrivacyManageUI luggagePrivacyManageUI) {
        this.f354730d = luggagePrivacyManageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f354730d.finish();
        return false;
    }
}
