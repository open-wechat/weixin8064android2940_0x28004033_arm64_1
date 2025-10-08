package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerItemSettingUI;

/* loaded from: classes.dex */
public final class j1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerItemSettingUI f24856d;

    public j1(RepairerItemSettingUI repairerItemSettingUI) {
        this.f24856d = repairerItemSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24856d.onBackPressed();
        return true;
    }
}
