package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;

/* loaded from: classes10.dex */
public class dg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyAliasCheckUI f151498d;

    public dg(SettingsModifyAliasCheckUI settingsModifyAliasCheckUI) {
        this.f151498d = settingsModifyAliasCheckUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
        modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
        modifyAliasLogStruct.f56335e = 7L;
        modifyAliasLogStruct.k();
        this.f151498d.onBackPressed();
        return true;
    }
}
