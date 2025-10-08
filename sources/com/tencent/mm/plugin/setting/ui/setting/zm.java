package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes9.dex */
public class zm implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f152278d;

    public zm(SettingsUI settingsUI) {
        this.f152278d = settingsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SettingsUI settingsUI = this.f152278d;
        Intent intent = new Intent(settingsUI.getContext(), (Class<?>) SettingsModifyAliasUI.class);
        intent.putExtra("WizardRootClass", SettingsAccountInfoUI.class.getCanonicalName());
        MMWizardActivity.O6(settingsUI.getContext(), intent);
    }
}
