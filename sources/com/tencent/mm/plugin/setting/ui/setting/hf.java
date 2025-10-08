package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class hf implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f151640a;

    /* renamed from: b */
    public final /* synthetic */ SettingsManageFindMoreUI f151641b;

    public hf(SettingsManageFindMoreUI settingsManageFindMoreUI, CheckBoxPreference checkBoxPreference) {
        this.f151641b = settingsManageFindMoreUI;
        this.f151640a = checkBoxPreference;
    }

    @Override // i90.t0
    public void a() {
        this.f151640a.Z(!r0.V());
    }

    @Override // i90.t0
    public void onSuccess() {
        CheckBoxPreference checkBoxPreference = this.f151640a;
        checkBoxPreference.V();
        nt0.w1.k();
        boolean zV = checkBoxPreference.V();
        SettingsManageFindMoreUI settingsManageFindMoreUI = this.f151641b;
        settingsManageFindMoreUI.U6(zV);
        settingsManageFindMoreUI.f151107h.put(10, Integer.valueOf(checkBoxPreference.V() ? 1 : 0));
    }
}
