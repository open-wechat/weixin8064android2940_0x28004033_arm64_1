package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class tf implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uf f152037d;

    public tf(uf ufVar) {
        this.f152037d = ufVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        long j16;
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI = this.f152037d.f152067d;
        int i17 = SettingsManageFindOtherServiceUI.f151120w;
        settingsManageFindOtherServiceUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "doSave.", null);
        Iterator it = settingsManageFindOtherServiceUI.f151106g.keySet().iterator();
        long j17 = 0;
        long j18 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue == 3) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_search_switch")) {
                    j16 = 2097152;
                    j18 |= j16;
                    j17 |= j16;
                }
            } else if (iIntValue == 10) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_look_switch")) {
                    j16 = 67108864;
                    j18 |= j16;
                    j17 |= j16;
                }
            } else if (iIntValue == 11) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_finder_switch")) {
                    j16 = 34359738368L;
                    j18 |= j16;
                    j17 |= j16;
                }
            } else if (iIntValue == 8) {
                if (((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_miniprogram_switch")) {
                    j16 = 16777216;
                    j18 |= j16;
                    j17 |= j16;
                }
            } else if (iIntValue == 7 && ((com.tencent.mm.ui.base.preference.h0) settingsManageFindOtherServiceUI.getPreferenceScreen()).q("settings_game_switch")) {
                j16 = 8388608;
                j18 |= j16;
                j17 |= j16;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "doSave. switchValue = " + j17 + ", WhichExtFunctionSwitch= " + j18, null);
        yp3.k0.a(settingsManageFindOtherServiceUI, 1, 2, j18, j17, new ag(settingsManageFindOtherServiceUI), false);
    }
}
