package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;

/* loaded from: classes10.dex */
public class m7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAliasUI f151805d;

    public m7(SettingsAliasUI settingsAliasUI) {
        this.f151805d = settingsAliasUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAliasUI settingsAliasUI = this.f151805d;
        ModifyAliasLogStruct modifyAliasLogStruct = settingsAliasUI.f150930q;
        modifyAliasLogStruct.f56335e = 7L;
        modifyAliasLogStruct.k();
        settingsAliasUI.onBackPressed();
        return true;
    }
}
