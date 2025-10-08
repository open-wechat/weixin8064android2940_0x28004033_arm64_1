package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* renamed from: com.tencent.mm.plugin.setting.ui.setting.if */
/* loaded from: classes9.dex */
public class Cif implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f151668a;

    /* renamed from: b */
    public final /* synthetic */ SettingsManageFindMoreUI f151669b;

    public Cif(SettingsManageFindMoreUI settingsManageFindMoreUI, CheckBoxPreference checkBoxPreference) {
        this.f151669b = settingsManageFindMoreUI;
        this.f151668a = checkBoxPreference;
    }

    @Override // i90.t0
    public void a() {
        this.f151668a.Z(!r0.V());
    }

    @Override // i90.t0
    public void onSuccess() {
        CheckBoxPreference checkBoxPreference = this.f151668a;
        checkBoxPreference.V();
        nt0.w1.k();
        boolean zV = checkBoxPreference.V();
        SettingsManageFindMoreUI settingsManageFindMoreUI = this.f151669b;
        settingsManageFindMoreUI.V6(zV, 34359738368L, 57);
        settingsManageFindMoreUI.f151107h.put(11, Integer.valueOf(checkBoxPreference.V() ? 1 : 0));
    }
}
