package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class jf implements i90.s0 {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f151706a;

    /* renamed from: b */
    public final /* synthetic */ int f151707b;

    /* renamed from: c */
    public final /* synthetic */ i90.s0 f151708c;

    /* renamed from: d */
    public final /* synthetic */ SettingsManageFindMoreUI f151709d;

    public jf(SettingsManageFindMoreUI settingsManageFindMoreUI, CheckBoxPreference checkBoxPreference, int i16, i90.s0 s0Var) {
        this.f151709d = settingsManageFindMoreUI;
        this.f151706a = checkBoxPreference;
        this.f151707b = i16;
        this.f151708c = s0Var;
    }

    @Override // i90.s0
    public void a() {
        this.f151706a.Z(!r0.V());
        i90.s0 s0Var = this.f151708c;
        if (s0Var != null) {
            s0Var.a();
        }
    }

    @Override // i90.s0
    public void onSuccess() {
        CheckBoxPreference checkBoxPreference = this.f151706a;
        checkBoxPreference.V();
        SettingsManageFindMoreUI settingsManageFindMoreUI = this.f151709d;
        int i16 = this.f151707b;
        if (i16 == 3) {
            settingsManageFindMoreUI.X6(checkBoxPreference, checkBoxPreference.V(), false);
        } else if (i16 == 10) {
            settingsManageFindMoreUI.U6(checkBoxPreference.V());
        } else if (i16 == 11) {
            settingsManageFindMoreUI.V6(checkBoxPreference.V(), 34359738368L, 57);
        } else if (i16 == 8) {
            boolean zV = checkBoxPreference.V();
            int i17 = SettingsManageFindMoreUI.f151103r;
            settingsManageFindMoreUI.V6(zV, 16777216L, 53);
        }
        int i18 = SettingsManageFindMoreUI.f151103r;
        settingsManageFindMoreUI.getClass();
        boolean zV2 = checkBoxPreference.V();
        if (i16 >= 0) {
            settingsManageFindMoreUI.f151107h.put(Integer.valueOf(i16), Integer.valueOf(zV2 ? 1 : 0));
        }
        i90.s0 s0Var = this.f151708c;
        if (s0Var != null) {
            s0Var.onSuccess();
        }
    }
}
