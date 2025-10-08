package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.Button;
import android.widget.CompoundButton;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;

/* loaded from: classes10.dex */
public class lg implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ Button f151780a;

    public lg(SettingsModifyAliasUI settingsModifyAliasUI, Button button) {
        this.f151780a = button;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
        modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
        modifyAliasLogStruct.f56335e = 5L;
        modifyAliasLogStruct.k();
        this.f151780a.setEnabled(z16);
    }
}
