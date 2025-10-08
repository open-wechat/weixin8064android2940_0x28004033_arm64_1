package com.tencent.mm.plugin.setting.ui.setting;

import android.content.SharedPreferences;
import android.media.RingtoneManager;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.Objects;

/* loaded from: classes9.dex */
public class kk implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsRingtoneUI f151750d;

    public kk(SettingsRingtoneUI settingsRingtoneUI) {
        this.f151750d = settingsRingtoneUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String string;
        String strE = com.tencent.mm.sdk.platformtools.a3.e();
        SettingsRingtoneUI settingsRingtoneUI = this.f151750d;
        SharedPreferences.Editor editorEdit = settingsRingtoneUI.getSharedPreferences(strE, 0).edit();
        int i16 = settingsRingtoneUI.f151224m;
        if (i16 != 0) {
            Uri ringtoneUri = settingsRingtoneUI.f151219e.getRingtoneUri(i16 - 1);
            Objects.toString(ringtoneUri);
            if (ringtoneUri != null) {
                string = ringtoneUri.toString();
                editorEdit.putString("settings.ringtone.name", RingtoneManager.getRingtone(settingsRingtoneUI, ringtoneUri).getTitle(settingsRingtoneUI));
                editorEdit.commit();
                ho.b.s().edit().putString("settings.ringtone", string).commit();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveSoundTone: %s", string);
                settingsRingtoneUI.finish();
                return true;
            }
            editorEdit.putString("settings.ringtone.name", settingsRingtoneUI.getString(R.string.iui));
        } else {
            editorEdit.putString("settings.ringtone.name", settingsRingtoneUI.getString(R.string.iui));
        }
        string = null;
        editorEdit.commit();
        ho.b.s().edit().putString("settings.ringtone", string).commit();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveSoundTone: %s", string);
        settingsRingtoneUI.finish();
        return true;
    }
}
