package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class ka implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsCreateAliasUI f151737d;

    public ka(SettingsCreateAliasUI settingsCreateAliasUI) {
        this.f151737d = settingsCreateAliasUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsCreateAliasUI settingsCreateAliasUI = this.f151737d;
        settingsCreateAliasUI.f150977h = settingsCreateAliasUI.f150974e.getText().toString().trim();
        if (!nt0.w1.s().equalsIgnoreCase(settingsCreateAliasUI.f150977h)) {
            tw4.e1.t(settingsCreateAliasUI.getContext(), settingsCreateAliasUI.getString(R.string.gyc, settingsCreateAliasUI.f150977h), settingsCreateAliasUI.getString(R.string.bb8), new ja(this), null);
            return true;
        }
        settingsCreateAliasUI.hideVKB();
        settingsCreateAliasUI.finish();
        return true;
    }
}
