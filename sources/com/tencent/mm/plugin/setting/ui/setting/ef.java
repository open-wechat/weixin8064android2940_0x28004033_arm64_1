package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class ef implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f151531a;

    /* renamed from: b */
    public final /* synthetic */ SettingsManageFindMoreUI f151532b;

    public ef(SettingsManageFindMoreUI settingsManageFindMoreUI, CheckBoxPreference checkBoxPreference) {
        this.f151532b = settingsManageFindMoreUI;
        this.f151531a = checkBoxPreference;
    }

    @Override // i90.t0
    public void a() {
        this.f151531a.Z(!r0.V());
    }

    @Override // i90.t0
    public void onSuccess() {
        CheckBoxPreference checkBoxPreference = this.f151531a;
        checkBoxPreference.V();
        nt0.w1.k();
        boolean zV = checkBoxPreference.V();
        SettingsManageFindMoreUI settingsManageFindMoreUI = this.f151532b;
        settingsManageFindMoreUI.V6(zV, 2097152L, 50);
        settingsManageFindMoreUI.f151107h.put(3, Integer.valueOf(checkBoxPreference.V() ? 1 : 0));
    }
}
