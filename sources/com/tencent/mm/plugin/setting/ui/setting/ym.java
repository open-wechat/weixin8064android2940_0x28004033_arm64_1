package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes9.dex */
public class ym implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f152243a;

    public ym(SettingsUI settingsUI) {
        this.f152243a = settingsUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        SettingsUI settingsUI = this.f152243a;
        Intent intent = new Intent(settingsUI.getContext(), (Class<?>) SettingsModifyAliasUI.class);
        intent.putExtra("WizardRootClass", SettingsAccountInfoUI.class.getCanonicalName());
        MMWizardActivity.O6(settingsUI.getContext(), intent);
    }
}
