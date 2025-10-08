package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class zf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsManageFindOtherServiceUI f152269d;

    public zf(SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI) {
        this.f152269d = settingsManageFindOtherServiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsManageFindOtherServiceUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI = this.f152269d;
        Iterator it = settingsManageFindOtherServiceUI.f151106g.keySet().iterator();
        long j16 = 0;
        long j17 = 0;
        boolean z16 = false;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue == 3) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).h("settings_search_switch");
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_search_switch")) {
                    j16 |= 2097152;
                    if (checkBoxPreference.V()) {
                        z16 = true;
                    } else {
                        j17 |= 2097152;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "finishBtn, settings_search_switch " + checkBoxPreference.V(), null);
                }
            } else if (iIntValue == 10) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_look_switch")) {
                    j16 |= 67108864;
                    CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).h("settings_look_switch");
                    if (checkBoxPreference2.V()) {
                        z16 = true;
                    } else {
                        j17 |= 67108864;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "finishBtn, settings_look_switch " + checkBoxPreference2.V(), null);
                }
            } else if (iIntValue == 11) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_finder_switch")) {
                    j16 |= 34359738368L;
                    CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).h("settings_finder_switch");
                    if (checkBoxPreference3.V()) {
                        z16 = true;
                    } else {
                        j17 |= 34359738368L;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "finishBtn, settings_finder_switch = " + checkBoxPreference3.V(), null);
                }
            } else if (iIntValue == 8) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_miniprogram_switch")) {
                    j16 |= 16777216;
                    CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).h("settings_miniprogram_switch");
                    if (checkBoxPreference4.V()) {
                        z16 = true;
                    } else {
                        j17 |= 16777216;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "finishBtn, settings_miniprogram_switch = " + checkBoxPreference4.V(), null);
                }
            } else if (iIntValue == 7 && ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_game_switch")) {
                j16 |= 8388608;
                CheckBoxPreference checkBoxPreference5 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).h("settings_game_switch");
                if (checkBoxPreference5.V()) {
                    z16 = true;
                } else {
                    j17 |= 8388608;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "finishBtn, settings_game_switch = " + checkBoxPreference5.V(), null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "finishBtn, switchValue = " + j17 + ", WhichExtFunctionSwitch = " + j16 + ", hasOpen = " + z16, null);
        if (z16) {
            yp3.k0.k(settingsManageFindOtherServiceUI, settingsManageFindOtherServiceUI.getString(R.string.ijp), new xf(this, j16, j17), false);
        } else {
            yp3.k0.a(this.f152269d, 1, 2, j16, j17, new yf(this), false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageFindOtherServiceUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
