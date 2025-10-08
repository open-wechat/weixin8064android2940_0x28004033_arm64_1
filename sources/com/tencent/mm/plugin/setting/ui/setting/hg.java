package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;

/* loaded from: classes10.dex */
public class hg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyAliasUI f151642d;

    public hg(SettingsModifyAliasUI settingsModifyAliasUI) {
        this.f151642d = settingsModifyAliasUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
        modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
        modifyAliasLogStruct.f56335e = 7L;
        modifyAliasLogStruct.f56337g = 2L;
        modifyAliasLogStruct.k();
        this.f151642d.onBackPressed();
        return true;
    }
}
