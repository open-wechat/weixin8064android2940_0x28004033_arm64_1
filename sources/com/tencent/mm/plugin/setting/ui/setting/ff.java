package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class ff implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f151566a;

    /* renamed from: b */
    public final /* synthetic */ SettingsManageFindMoreUI f151567b;

    public ff(SettingsManageFindMoreUI settingsManageFindMoreUI, CheckBoxPreference checkBoxPreference) {
        this.f151567b = settingsManageFindMoreUI;
        this.f151566a = checkBoxPreference;
    }

    @Override // i90.t0
    public void a() {
        this.f151566a.Z(!r0.V());
    }

    @Override // i90.t0
    public void onSuccess() {
        CheckBoxPreference checkBoxPreference = this.f151566a;
        checkBoxPreference.V();
        nt0.w1.k();
        boolean zV = checkBoxPreference.V();
        int i16 = SettingsManageFindMoreUI.f151103r;
        SettingsManageFindMoreUI settingsManageFindMoreUI = this.f151567b;
        settingsManageFindMoreUI.V6(zV, 16777216L, 53);
        settingsManageFindMoreUI.f151107h.put(8, Integer.valueOf(checkBoxPreference.V() ? 1 : 0));
    }
}
