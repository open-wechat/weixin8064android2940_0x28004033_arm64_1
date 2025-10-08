package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.util.Iterator;
import wq4.cj0;

/* loaded from: classes9.dex */
public class wf implements lp3.u {

    /* renamed from: a */
    public final /* synthetic */ xf f152161a;

    public wf(xf xfVar) {
        this.f152161a = xfVar;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        boolean z17;
        xf xfVar = this.f152161a;
        if (cj0Var == null || !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showTipDialog, response no.", null);
            yp3.k0.l(xfVar.f152194c.f152269d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showTipDialog, response yes.", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI = xfVar.f152194c.f152269d;
        settingsManageFindOtherServiceUI.f151123u.postDelayed(new bg(settingsManageFindOtherServiceUI), 1000L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showTipDialog time = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        zf zfVar = xfVar.f152194c;
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI2 = zfVar.f152269d;
        Iterator it = settingsManageFindOtherServiceUI2.f151106g.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue != 3) {
                if (iIntValue != 10) {
                    if (iIntValue != 11) {
                        if (iIntValue == 7 && ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).q("settings_game_switch") && ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).h("settings_game_switch")).V()) {
                            z17 = true;
                            break;
                        }
                    } else if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).q("settings_finder_switch") && ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).h("settings_finder_switch")).V()) {
                        z17 = true;
                        break;
                    }
                } else if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).q("settings_look_switch") && ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).h("settings_look_switch")).V()) {
                    z17 = true;
                    break;
                }
            } else if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).q("settings_search_switch") && ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI2.getPreferenceScreen()).h("settings_search_switch")).V()) {
                z17 = true;
                break;
            }
        }
        z17 = false;
        if (z17) {
            zfVar.f152269d.f151123u.postDelayed(new vf(this), 500L);
        }
    }
}
