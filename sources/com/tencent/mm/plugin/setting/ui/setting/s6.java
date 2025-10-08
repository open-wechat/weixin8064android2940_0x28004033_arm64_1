package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class s6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutSystemUI f152001d;

    public s6(SettingsAboutSystemUI settingsAboutSystemUI) {
        this.f152001d = settingsAboutSystemUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutSystemUI", "lo-nfc-goTosetNfcSwitch user go set system nfc switch", null);
        SettingsAboutSystemUI settingsAboutSystemUI = this.f152001d;
        settingsAboutSystemUI.f150889g = true;
        Intent intent = new Intent("android.settings.NFC_SETTINGS");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(settingsAboutSystemUI, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$4", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsAboutSystemUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsAboutSystemUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$4", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
