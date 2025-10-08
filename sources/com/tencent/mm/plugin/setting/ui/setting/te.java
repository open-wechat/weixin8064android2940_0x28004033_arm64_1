package com.tencent.mm.plugin.setting.ui.setting;

import android.content.ComponentName;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.ChangeLanguageEvent;
import com.tencent.mm.plugin.setting.SwitchAccountReceiver;
import com.tencent.mm.plugin.setting.ui.widget.FontSelectorView;
import com.tencent.mm.ui.base.preference.MMPreference;
import java.util.Locale;

/* loaded from: classes9.dex */
public class te implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsLanguageUI f152036d;

    public te(SettingsLanguageUI settingsLanguageUI) {
        this.f152036d = settingsLanguageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsLanguageUI settingsLanguageUI = this.f152036d;
        String str = settingsLanguageUI.f151094i;
        boolean z16 = settingsLanguageUI.f151095m;
        com.tencent.mm.sdk.platformtools.m2.j(MMPreference.TAG, "saveLanguage language: %s notauth %s", str, Boolean.valueOf(z16));
        ft4.f stateCenter = settingsLanguageUI.getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new tp3.y("select_view_language", str));
        }
        Locale localeR = com.tencent.mm.sdk.platformtools.k2.r(str);
        if ("language_default".equalsIgnoreCase(str)) {
            localeR = com.tencent.mm.sdk.platformtools.k2.f182306a;
            Locale.setDefault(localeR);
        }
        settingsLanguageUI.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 4);
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putString("language_key", str);
        com.tencent.mm.sdk.platformtools.g8.a("language_key", str);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LocaleUtil", "save application lang as:".concat(str), null);
        ChangeLanguageEvent changeLanguageEvent = new ChangeLanguageEvent();
        changeLanguageEvent.f51378g.f214436a = str;
        changeLanguageEvent.e();
        com.tencent.mm.sdk.platformtools.d9.f182035a = str;
        com.tencent.mm.sdk.platformtools.t9.a();
        com.tencent.mm.sdk.platformtools.k9 k9Var = com.tencent.mm.sdk.platformtools.s9.f182492a.f182434a;
        if (k9Var != null) {
            k9Var.reload();
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
        com.tencent.mm.plugin.expansions.i0.h(str);
        com.tencent.mm.sdk.platformtools.k2.t(settingsLanguageUI, localeR);
        com.tencent.mm.sdk.platformtools.g8.a("system_property_key_locale", str);
        com.tencent.mm.sdk.platformtools.a3.f181964e = js4.i.e(settingsLanguageUI.getApplication().getResources(), settingsLanguageUI.getApplication(), false);
        com.tencent.mm.storage.e9.s();
        com.tencent.xweb.z2.D(localeR);
        if (z16) {
            ((com.tencent.mm.app.p7) hp3.g.b()).r(new Intent().putExtra("Intro_Need_Clear_Top ", true), settingsLanguageUI);
        } else {
            rg0.j1.d().g(new nt0.z9(new ue(settingsLanguageUI), null));
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(com.tencent.mm.ui.v2.f197718a, "com.tencent.mm.booter.MMReceivers$ToolsProcessReceiver"));
            intent.putExtra("tools_process_action_code_key", "com.tencent.mm.intent.ACTION_RELOAD_RESOURCES");
            intent.putExtra("tools_language", str);
            com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
            Intent intent2 = new Intent(settingsLanguageUI, (Class<?>) SwitchAccountReceiver.class);
            intent2.putExtra("switch_process_action_code_key", "action_reload_resources");
            intent2.putExtra("switch_language", str);
            com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent2);
            FontSelectorView.f152282w = 8;
            ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().f263467a.clear();
            Intent intent3 = new Intent();
            intent3.putExtra("Intro_Need_Clear_Top ", true);
            ((com.tencent.mm.app.p7) hp3.g.b()).r(intent3, settingsLanguageUI);
        }
        return true;
    }
}
