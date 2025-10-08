package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class uf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsManageFindOtherServiceUI f152067d;

    public uf(SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI) {
        this.f152067d = settingsManageFindOtherServiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI = this.f152067d;
        String string = settingsManageFindOtherServiceUI.getString(R.string.f48807io4);
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI2 = this.f152067d;
        tw4.e1.z(settingsManageFindOtherServiceUI, string, null, settingsManageFindOtherServiceUI2.getString(R.string.io5), settingsManageFindOtherServiceUI2.getString(R.string.f48806io3), new sf(this), new tf(this));
        return true;
    }
}
