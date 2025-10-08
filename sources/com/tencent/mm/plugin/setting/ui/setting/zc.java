package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class zc implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidFinishUI f152266a;

    public zc(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        this.f152266a = settingsHearingAidFinishUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            SettingsHearingAidFinishUI settingsHearingAidFinishUI = this.f152266a;
            if (settingsHearingAidFinishUI.f151022n) {
                SettingsHearingAidFinishUI.K6(settingsHearingAidFinishUI);
                return;
            }
            Intent intent = new Intent(settingsHearingAidFinishUI, (Class<?>) SettingsHearingAidInitUI.class);
            intent.putExtra("result_code", 0);
            intent.putExtra("audio_reoptimize", true);
            intent.addFlags(603979776);
            SettingsHearingAidFinishUI settingsHearingAidFinishUI2 = this.f152266a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(settingsHearingAidFinishUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$7$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsHearingAidFinishUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(settingsHearingAidFinishUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$7$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsHearingAidFinishUI.finish();
        }
    }
}
