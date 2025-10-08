package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.tencent.mm.plugin.account.ui.MobileInputUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class sl implements zp3.s {

    /* renamed from: a */
    public final /* synthetic */ SettingsSwitchAccountUI f152017a;

    public sl(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f152017a = settingsSwitchAccountUI;
    }

    public void a(String str) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f152017a;
        if (!zK0) {
            if (settingsSwitchAccountUI.f151284q != 0) {
                settingsSwitchAccountUI.K6(str);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "switch to %s, current %s", str, settingsSwitchAccountUI.f151282o);
            if (str.equals(settingsSwitchAccountUI.f151282o)) {
                settingsSwitchAccountUI.finish();
                return;
            } else {
                settingsSwitchAccountUI.N6();
                com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putString("last_switch_account_to_wx_username", str).commit();
                return;
            }
        }
        if (settingsSwitchAccountUI.f151284q != 0) {
            Intent intent = new Intent(settingsSwitchAccountUI, (Class<?>) MobileInputUI.class);
            intent.putExtra("mobile_input_purpose", 1);
            intent.putExtra("from_switch_account", true);
            SettingsSwitchAccountUI settingsSwitchAccountUI2 = this.f152017a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(settingsSwitchAccountUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI$5", "onClickAvatar", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsSwitchAccountUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(settingsSwitchAccountUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI$5", "onClickAvatar", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            tw4.f.g(settingsSwitchAccountUI);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(((HashMap) settingsSwitchAccountUI.f151287t).size() > 1 ? 1 : 0);
        objArr[1] = 11;
        nt0.wb wbVar = nt0.wb.f314525c;
        objArr[2] = wbVar.g();
        objArr[3] = wbVar.f();
        objArr[4] = vn.w0.k();
        g0Var.c(14978, objArr);
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Global_AffiliateAccount_Int, -1);
        String str2 = (String) rg0.j1.u().d().l(274436, null);
        boolean z16 = (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("AffiliatedAcctRegSwitch", 0) == 0 && i16 == -1) ? false : true;
        ho.j jVarB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b();
        if (i16 == -1) {
            i16 = 0;
        }
        int iB = jVarB.b("AffiliatedAcctRegScene", i16);
        if (!rg0.j1.b().n() || !"CN".equalsIgnoreCase(str2) || !z16) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0);
            sharedPreferences.edit().putString("last_switch_account_to_wx_username", "").commit();
            sharedPreferences.edit().putBoolean("last_switch_account_to_regui", false).commit();
            settingsSwitchAccountUI.N6();
            return;
        }
        Object[] objArr2 = new Object[5];
        objArr2[0] = Integer.valueOf(((HashMap) settingsSwitchAccountUI.f151287t).size() > 1 ? 1 : 0);
        objArr2[1] = 12;
        objArr2[2] = wbVar.g();
        objArr2[3] = wbVar.f();
        objArr2[4] = vn.w0.k();
        g0Var.c(14978, objArr2);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsSwitchAccountUI.getContext(), 1, false);
        i1Var.f198461i = new ql(this, iB);
        i1Var.f198469q = new rl(this, iB);
        i1Var.u();
    }
}
