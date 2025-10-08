package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.preference.PluginPreference;
import com.tencent.mm.repairer.config.global.RepairerConfigQQAssistant;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.PluginTextPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import wq4.ad3;

/* loaded from: classes7.dex */
public class SettingsPluginsUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f151200g = new dk();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151201e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f151202f;

    public final void M6() {
        ((com.tencent.mm.ui.base.preference.h0) this.f151201e).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(new PreferenceSmallCategory(this, null), -1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean zT = nt0.w1.t();
        if (!zT) {
            zT = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BindQQSwitch"), 1) == 1;
        }
        if (!zT) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "summerqq BindQQSwitch off", null);
        }
        com.tencent.mm.sdk.platformtools.i9 i9Var = com.tencent.mm.sdk.platformtools.i9.HomePluginQQMail;
        if (!i9Var.h() && zT) {
            oq4.l.g("qqmail");
            PluginPreference pluginPreference = new PluginPreference(this, null);
            if (pluginPreference.T("qqmail")) {
                pluginPreference.S(pluginPreference.L);
                if ((nt0.w1.o() & 1) == 0) {
                    arrayList.add(pluginPreference);
                } else if (cv0.c.d()) {
                    arrayList2.add(pluginPreference);
                }
            }
        }
        if (qy1.d.g().c(new RepairerConfigQQAssistant()) == 1 && !nt0.b2.X()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "add QQAssistant to Settings", null);
            PluginPreference pluginPreference2 = new PluginPreference(this, null);
            pluginPreference2.V("gh_051d9102de63", getString(R.string.f47094nd4));
            pluginPreference2.S(pluginPreference2.L);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_051d9102de63", true);
            if (d3VarN != null) {
                if (d3VarN.u2()) {
                    arrayList.add(pluginPreference2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "QQAssistant installed", null);
                } else {
                    arrayList2.add(pluginPreference2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "QQAssistant uninstalled", null);
                }
            }
        }
        if (!i9Var.h()) {
            oq4.l.g("readerapp");
            if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
                PluginPreference pluginPreference3 = new PluginPreference(this, null);
                if (pluginPreference3.T("newsapp")) {
                    pluginPreference3.S(pluginPreference3.L);
                    if ((nt0.w1.o() & 524288) == 0) {
                        arrayList.add(pluginPreference3);
                    } else if (cv0.c.d()) {
                        arrayList2.add(pluginPreference3);
                    }
                }
            }
        }
        if (!com.tencent.mm.sdk.platformtools.i9.MeSetSecurityFacebook.h()) {
            PluginPreference pluginPreference4 = new PluginPreference(this, null);
            if (pluginPreference4.T("facebookapp")) {
                pluginPreference4.S(pluginPreference4.L);
                if ((nt0.w1.o() & 8192) == 0) {
                    arrayList.add(pluginPreference4);
                } else if (cv0.c.c()) {
                    arrayList2.add(pluginPreference4);
                }
            }
        }
        oq4.l.g("masssend");
        if (!nt0.w1.y()) {
            PluginPreference pluginPreference5 = new PluginPreference(this, null);
            if (pluginPreference5.T("masssendapp")) {
                pluginPreference5.S(pluginPreference5.L);
                if ((nt0.w1.o() & 65536) == 0) {
                    arrayList.add(pluginPreference5);
                } else {
                    arrayList2.add(pluginPreference5);
                }
            }
        }
        PluginPreference pluginPreference6 = new PluginPreference(this, null);
        pluginPreference6.V("gh_43f2581f6fd6", getString(R.string.c5n));
        pluginPreference6.S(pluginPreference6.L);
        ((l14.w) ((m14.e) bv4.n0.c(m14.e.class))).getClass();
        if (com.tencent.mm.plugin.sport.model.c0.e()) {
            arrayList.add(pluginPreference6);
        } else {
            arrayList2.add(pluginPreference6);
        }
        boolean zE = jc3.i.da().e(1);
        this.f151202f = zE;
        pluginPreference6.Q = zE;
        PluginPreference pluginPreference7 = new PluginPreference(this, null);
        pluginPreference7.V("gh_3dfda90e39d6", getString(R.string.bvz));
        pluginPreference7.S(pluginPreference7.L);
        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_3dfda90e39d6", true);
        if (d3VarN2 != null ? d3VarN2.u2() : false) {
            arrayList.add(pluginPreference7);
        } else {
            arrayList2.add(pluginPreference7);
        }
        PluginPreference pluginPreference8 = new PluginPreference(this, null);
        pluginPreference8.V("gh_b4af18eac3d5", getString(R.string.hkx));
        pluginPreference8.S(pluginPreference8.L);
        com.tencent.mm.storage.d3 d3VarN3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_b4af18eac3d5", true);
        if (d3VarN3 != null ? d3VarN3.u2() : false) {
            arrayList.add(pluginPreference8);
        }
        PluginPreference pluginPreference9 = new PluginPreference(this, null);
        pluginPreference9.V("gh_f0a92aa7146c", getString(R.string.hkw));
        pluginPreference9.S(pluginPreference9.L);
        com.tencent.mm.storage.d3 d3VarN4 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_f0a92aa7146c", true);
        if (d3VarN4 != null ? d3VarN4.u2() : false) {
            arrayList.add(pluginPreference9);
        } else {
            rg0.j1.i();
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SHOW_PAY_COLLECTION_FLAG_INT_SYNC, 0)).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "SETTING_PLUGIN_SHOW_PAY_COLLECTION Flag :%s", Integer.valueOf(iIntValue));
            if (iIntValue == 1) {
                arrayList2.add(pluginPreference9);
            }
        }
        PluginPreference pluginPreference10 = new PluginPreference(this, null);
        pluginPreference10.V("gh_e087bb5b95e6", getString(R.string.hkv));
        pluginPreference10.S(pluginPreference10.L);
        com.tencent.mm.storage.d3 d3VarN5 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_e087bb5b95e6", true);
        if (d3VarN5 != null ? d3VarN5.u2() : false) {
            arrayList.add(pluginPreference10);
        } else {
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_add_pay_business_collection_open_config, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "addPayBusinessCollection openConfig \uff1a%s ", Boolean.valueOf(zNa));
            if (zNa) {
                arrayList2.add(pluginPreference10);
            }
        }
        if (1 != ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_minishop_plugin_enabled, 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "addMiniShopHelperIfNeed, not need", null);
        } else {
            PluginPreference pluginPreference11 = new PluginPreference(this, null);
            pluginPreference11.V("gh_579db1f2cf89", getString(R.string.fuv));
            pluginPreference11.S(pluginPreference11.L);
            com.tencent.mm.storage.d3 d3VarN6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_579db1f2cf89", true);
            if (d3VarN6 != null ? d3VarN6.u2() : false) {
                arrayList.add(pluginPreference11);
            } else {
                int iIntValue2 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SHOW_MINI_SHOP_HELPER_FLAG_INT_SYNC, 0)).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "addMiniShopHelperIfNeed, USERINFO_SETTING_PLUGIN_SHOW_MINI_SHOP_HELPER_FLAG_INT_SYNC: " + iIntValue2, null);
                if (1 == iIntValue2) {
                    arrayList2.add(pluginPreference11);
                }
            }
        }
        if (!com.tencent.mm.sdk.platformtools.i9.HomePluginWeGame.h() && !((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            PluginPreference pluginPreference12 = new PluginPreference(this, null);
            pluginPreference12.V("gh_25d9ac85a4bc", getString(R.string.fvy));
            pluginPreference12.S(pluginPreference12.L);
            com.tencent.mm.storage.d3 d3VarN7 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_25d9ac85a4bc", true);
            if (d3VarN7 != null ? d3VarN7.u2() : false) {
                arrayList.add(pluginPreference12);
            } else {
                arrayList2.add(pluginPreference12);
            }
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("LinkedinPluginClose");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD) || com.tencent.mm.sdk.platformtools.x8.O(strD, 0) == 0) {
            PluginPreference pluginPreference13 = new PluginPreference(this, null);
            if (pluginPreference13.T("linkedinplugin")) {
                pluginPreference13.S(pluginPreference13.L);
                boolean z16 = (nt0.w1.o() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0;
                boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().l(286721, null));
                if (z16 && z17) {
                    arrayList.add(pluginPreference13);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            PluginTextPreference pluginTextPreference = new PluginTextPreference(this);
            pluginTextPreference.M = R.raw.setting_plugin_install;
            pluginTextPreference.N = pluginTextPreference.f186180d.getString(R.string.iwp);
            ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(pluginTextPreference, -1);
        }
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SWITCH_NAMES_STRING, "");
        Iterator it = arrayList.iterator();
        PluginPreference pluginPreference14 = null;
        while (it.hasNext()) {
            PluginPreference pluginPreference15 = (PluginPreference) it.next();
            pluginPreference15.S = 1.0f;
            if (str.contains(pluginPreference15.K)) {
                pluginPreference15.Q = true;
                if (pluginPreference14 == null) {
                    pluginPreference14 = pluginPreference15;
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(pluginPreference15, -1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(new PreferenceSmallCategory(this, null), -1);
        PluginTextPreference pluginTextPreference2 = new PluginTextPreference(this);
        pluginTextPreference2.M = R.raw.setting_plugin_uninstall;
        pluginTextPreference2.N = pluginTextPreference2.f186180d.getString(R.string.iwv);
        ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(pluginTextPreference2, -1);
        if (arrayList2.isEmpty()) {
            PluginEmptyTextPreference pluginEmptyTextPreference = new PluginEmptyTextPreference(this, null, 0);
            pluginEmptyTextPreference.L = getString(R.string.iwj);
            ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(pluginEmptyTextPreference, -1);
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            PluginPreference pluginPreference16 = (PluginPreference) it5.next();
            pluginPreference16.S = 0.5f;
            if (str.contains(pluginPreference16.K)) {
                pluginPreference16.Q = true;
                if (pluginPreference14 == null) {
                    pluginPreference14 = pluginPreference16;
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(pluginPreference16, -1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151201e).d(new PreferenceSmallCategory(this, null), -1);
        if (pluginPreference14 != null) {
            setSelection(((com.tencent.mm.ui.base.preference.h0) this.f151201e).o(pluginPreference14.f186190q));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50468ch;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iwi);
        setBackBtn(new ek(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151201e = getPreferenceScreen();
        initView();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(14098, 5);
        g0Var.c(12846, 1);
        ((nt0.w6) nt0.x7.a()).f("gh_43f2581f6fd6", "");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r7, com.tencent.mm.ui.base.preference.Preference r8) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsPluginsUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeLongClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference, View view) {
        return super.onPreferenceTreeLongClick(rVar, preference, view);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_f0a92aa7146c", true);
        boolean zU2 = d3VarN != null ? d3VarN.u2() : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "needGetReceipAssistPlugin result\uff1a%s", Boolean.valueOf(zU2));
        if (!zU2) {
            rg0.j1.d().a(2745, this);
            rg0.j1.d().g(new lp3.a0());
        }
        if (1 != ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_minishop_plugin_enabled, 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "fetchMiniShopHelperPluginShowStatusIfNeed, not need", null);
        } else {
            com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_579db1f2cf89", true);
            boolean zU22 = d3VarN2 != null ? true ^ d3VarN2.u2() : true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "fetchMiniShopHelperPluginShowStatusIfNeed, needFetch: " + zU22, null);
            if (zU22) {
                rg0.j1.d().a(4158, this);
                rg0.j1.d().g(new lp3.z());
            }
        }
        M6();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (!(n1Var instanceof lp3.a0)) {
            if (n1Var instanceof lp3.z) {
                rg0.j1.d().s(4158, this);
                if (i16 != 0 && i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsPluginsUI", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                    return;
                }
                if (((lp3.z) n1Var).f299193f) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "need to show unstall MiniShopHelperPlugin", null);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SHOW_MINI_SHOP_HELPER_FLAG_INT_SYNC, 1);
                } else {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SHOW_MINI_SHOP_HELPER_FLAG_INT_SYNC, 0);
                }
                M6();
                return;
            }
            return;
        }
        rg0.j1.d().s(2745, this);
        if (i16 != 0 && i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsPluginsUI", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        ad3 ad3Var = ((lp3.a0) n1Var).f299066f;
        if (ad3Var == null) {
            ad3Var = new ad3();
        }
        if (ad3Var.f394665d == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPluginsUI", "need to show unstall ReceipAssistPlugin", null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SHOW_PAY_COLLECTION_FLAG_INT_SYNC, 1);
        } else {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_PLUGIN_SHOW_PAY_COLLECTION_FLAG_INT_SYNC, 0);
        }
        M6();
    }
}
