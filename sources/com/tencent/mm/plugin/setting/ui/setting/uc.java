package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class uc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidFinishUI f152065d;

    public uc(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        this.f152065d = settingsHearingAidFinishUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsHearingAidFinishUI settingsHearingAidFinishUI = this.f152065d;
        Intent intent = new Intent(settingsHearingAidFinishUI, (Class<?>) SettingsHearingAidInitUI.class);
        intent.putExtra("result_code", 0);
        intent.putExtra("audio_test_abandon", true);
        intent.addFlags(603979776);
        SettingsHearingAidFinishUI settingsHearingAidFinishUI2 = this.f152065d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(settingsHearingAidFinishUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsHearingAidFinishUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsHearingAidFinishUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsHearingAidFinishUI.finish();
        return false;
    }
}
