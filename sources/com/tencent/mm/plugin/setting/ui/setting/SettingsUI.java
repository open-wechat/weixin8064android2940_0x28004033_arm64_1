package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupCoreResetEvent;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.autogen.events.ExDeviceSettingShowEvent;
import com.tencent.mm.autogen.events.FcmUnRegisterEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.autogen.mmdata.rpt.VoiceToTextChatInterfaceStruct;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.base.preference.ButtonPreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.IconSwitchKeyValuePreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SwitchKeyValuePreference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.f96;

@rg0.a2
/* loaded from: classes9.dex */
public class SettingsUI extends MMReportPreference implements ht4.x0 {
    public static final /* synthetic */ int C = 0;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f151329f;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.i1 f151331h;

    /* renamed from: n */
    public com.tencent.mm.sdk.platformtools.e4 f151334n;

    /* renamed from: o */
    public com.tencent.mm.sdk.platformtools.e4 f151335o;

    /* renamed from: t */
    public b f151340t;

    /* renamed from: x */
    public com.tencent.mm.ui.widget.dialog.g0 f151344x;

    /* renamed from: y */
    public View f151345y;

    /* renamed from: z */
    public CheckBox f151346z;

    /* renamed from: g */
    public ProgressDialog f151330g = null;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f151332i = null;

    /* renamed from: m */
    public com.tencent.mm.modelbase.u0 f151333m = null;

    /* renamed from: p */
    public com.tencent.mm.modelbase.u0 f151336p = null;

    /* renamed from: q */
    public boolean f151337q = false;

    /* renamed from: r */
    public boolean f151338r = false;

    /* renamed from: s */
    public final x20.j f151339s = new hn(this);

    /* renamed from: u */
    public final int f151341u = 1;

    /* renamed from: v */
    public final int f151342v = 2;

    /* renamed from: w */
    public final int f151343w = 3;
    public com.tencent.mm.sdk.platformtools.e4 A = null;
    public com.tencent.mm.modelbase.u0 B = null;

    public static void M6(SettingsUI settingsUI) {
        settingsUI.getClass();
        if (rg0.j1.b().u()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (com.tencent.mm.ui.oj.A() && !nt0.w1.y()) {
                com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                mn mnVar = new mn(settingsUI);
                settingsUI.f151332i = mnVar;
                s1VarD.a(281, mnVar);
                ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
                com.tencent.mm.modelsimple.n1 n1Var = new com.tencent.mm.modelsimple.n1(2, 0, 0, "");
                rg0.j1.d().g(n1Var);
                settingsUI.N6();
                com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new nn(settingsUI, n1Var), false);
                settingsUI.f151334n = e4Var;
                e4Var.c(5000L, 5000L);
                settingsUI.f151330g = tw4.e1.P(settingsUI, settingsUI.getString(R.string.yv), settingsUI.getString(R.string.l7z), true, true, new on(settingsUI, n1Var));
                return;
            }
        }
        settingsUI.N6();
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new pn(settingsUI), false);
        settingsUI.f151335o = e4Var2;
        e4Var2.c(3000L, 3000L);
        settingsUI.f151330g = tw4.e1.P(settingsUI, settingsUI.getString(R.string.yv), settingsUI.getString(R.string.lbe), true, true, new qn(settingsUI));
    }

    public final void N6() {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        sn snVar = new sn(this);
        this.f151333m = snVar;
        s1VarD.a(282, snVar);
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        rg0.j1.d().g(new com.tencent.mm.modelsimple.r0(0));
    }

    public final void O6(boolean z16) {
        com.tencent.mm.sdk.platformtools.f3.b("welcome_page_show");
        if (z16) {
            ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).getClass();
            com.tencent.mm.booter.notification.l0.f60595a.f60598a.getClass();
            com.tencent.mm.sdk.platformtools.r4 r4Var = (com.tencent.mm.sdk.platformtools.r4) com.tencent.mm.network.u2.j();
            r4Var.getClass();
            r4Var.putString("com.tencent.preference.notification.key.all.notified.msgid", "");
        } else {
            ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).getClass();
            com.tencent.mm.booter.notification.l0.f60595a.b(-1, null);
        }
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = false;
        backupProcessMgrExitEvent.e();
        ((com.tencent.mm.app.f7) hp3.g.a()).getClass();
        com.tencent.mm.ui.nb.e();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).h();
        finish();
        if (qp4.p.f338844a != null) {
            com.tencent.mm.ui.nb.d(getContext(), z16, 2);
        }
    }

    public final b P6() {
        if (this.f151340t == null) {
            g gVar = g.f151584a;
            this.f151340t = new e(this.f151329f, "settings_chatting");
        }
        return this.f151340t;
    }

    public final String Q6() {
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_welab");
        return (normalIconNewTipPreference == null || com.tencent.mm.sdk.platformtools.x8.K0(normalIconNewTipPreference.f186155p0)) ? (normalIconNewTipPreference == null || com.tencent.mm.sdk.platformtools.x8.J0(normalIconNewTipPreference.f186186m)) ? "" : normalIconNewTipPreference.f186186m.toString() : normalIconNewTipPreference.f186155p0;
    }

    public final boolean R6() {
        AppCompatActivity context = getContext();
        Intent intent = new Intent(this, (Class<?>) SettingsPersonalInfoUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetAccount", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetAccount", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    public final boolean S6() {
        Intent intent = new Intent(this, (Class<?>) SettingsCareModeIntro.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetCareMode", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetCareMode", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    public final boolean T6() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11545, 4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_CloseWeChat", null);
        if (this.f151345y == null) {
            View viewInflate = View.inflate(getContext(), R.layout.cl9, null);
            this.f151345y = viewInflate;
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.mq3);
            this.f151346z = checkBox;
            checkBox.setChecked(true);
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f151344x;
        if (g0Var == null) {
            this.f151344x = tw4.e1.q(getContext(), null, this.f151345y, getString(R.string.gis), getString(R.string.sg), new an(this), new bn(this));
        } else {
            g0Var.show();
        }
        return true;
    }

    public final boolean U6() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11545, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_LogoutOutside", null);
        g0Var.c(11545, 3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_LogoutConfirm", null);
        g0Var.idkeyStat(99L, 145L, 1L, false);
        if (rg0.j1.d() != null && rg0.j1.d().f66669d != null) {
            rg0.j1.d().f66669d.x(false);
        }
        Z6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_LogoutOutside", null);
        return true;
    }

    public final void V6() {
        tw4.e1.B(getContext(), getString(R.string.giw), null, getString(R.string.bln), getString(R.string.sg), true, new zm(this), null);
    }

    public final void W6() {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
        r1Var.g(getString(R.string.is3));
        r1Var.n(getString(R.string.is2));
        r1Var.l(new ym(this));
        r1Var.a(true);
        r1Var.o();
    }

    public final void X6() {
        Intent intent = new Intent(this, (Class<?>) SettingsSwitchAccountUI.class);
        intent.putExtra("key_scene", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "jumpToSwitchAccount", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "jumpToSwitchAccount", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Y6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "oneliang logout mm", null);
        ((com.tencent.mm.app.f7) hp3.g.a()).getClass();
        com.tencent.mm.booter.p2.c();
        rg0.j1.u().d().e(this);
        LogoutEvent logoutEvent = new LogoutEvent();
        dl.ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = 0;
        logoutEvent.e();
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = true;
        backupProcessMgrExitEvent.e();
        com.tencent.mm.sdk.platformtools.f3.b("show_whatsnew");
        rg0.k2.a(this, true);
        com.tencent.mm.plugin.report.service.f0.e(8);
        rg0.y yVarN = rg0.j1.n();
        yVarN.getClass();
        yVarN.f345592b.g(new nt0.z9(new rg0.p(yVarN), "reset accinfo"));
        new BackupCoreResetEvent().e();
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putBoolean("last_logout_switch_account", false).commit();
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("Intro_Switch", true);
        ((com.tencent.mm.app.p7) hp3.g.b()).r(intent, getContext());
        finish();
    }

    public final void Z6() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsUI", "dklogout User LOGOUT Now uin:%d , clear cookie", Integer.valueOf(rg0.j1.b().h()));
        new FcmUnRegisterEvent().e();
        ((com.tencent.mm.plugin.expt.pageflow.l) ((iw1.n0) bv4.n0.c(iw1.n0.class))).ga();
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        gn gnVar = new gn(this);
        this.f151336p = gnVar;
        s1VarD.a(255, gnVar);
        com.tencent.mm.modelsimple.w0 w0Var = new com.tencent.mm.modelsimple.w0(2);
        w0Var.f67298f = 2;
        rg0.j1.d().g(w0Var);
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new in(this, w0Var), false);
        this.f151334n = e4Var;
        e4Var.c(12000L, 12000L);
        this.f151330g = tw4.e1.P(this, getString(R.string.yv), getString(R.string.lbe), true, false, new jn(this, w0Var));
        if (rg0.j1.a()) {
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String strS = nt0.w1.s();
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            nt0.l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, false));
        }
    }

    public final void a7(boolean z16) {
        Object obj;
        VoiceToTextChatInterfaceStruct voiceToTextChatInterfaceStruct = new VoiceToTextChatInterfaceStruct();
        Pair pairC = jc3.i.ga().c(new nc3.c(34));
        if (z16) {
            voiceToTextChatInterfaceStruct.f58775d = 5L;
        } else {
            voiceToTextChatInterfaceStruct.f58775d = 4L;
        }
        Object obj2 = pairC.first;
        if (obj2 == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NONE) {
            voiceToTextChatInterfaceStruct.f58777f = 2L;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(Q6())) {
                voiceToTextChatInterfaceStruct.f58776e = voiceToTextChatInterfaceStruct.b("tips", Q6(), true);
            }
        } else {
            voiceToTextChatInterfaceStruct.f58777f = 1L;
            voiceToTextChatInterfaceStruct.f58778g = ((com.tencent.mm.plugin.newtips.model.q) obj2).f143563e;
            if (obj2 == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE && (obj = pairC.second) != null && !com.tencent.mm.sdk.platformtools.x8.K0(((f96) obj).f398895e)) {
                voiceToTextChatInterfaceStruct.f58776e = voiceToTextChatInterfaceStruct.b("tips", ((f96) pairC.second).f398895e, true);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(Q6())) {
                voiceToTextChatInterfaceStruct.f58776e = voiceToTextChatInterfaceStruct.b("tips", Q6(), true);
            }
        }
        lc3.a aVar = lc3.b.f297466a;
        voiceToTextChatInterfaceStruct.f58779h = !aVar.b(com.tencent.mm.sdk.platformtools.a3.f181960a) ? this.f151342v : aVar.c() ? this.f151341u : this.f151343w;
        voiceToTextChatInterfaceStruct.k();
    }

    public final void b7() {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        un unVar = new un(this);
        this.f151336p = unVar;
        s1VarD.a(255, unVar);
        com.tencent.mm.modelsimple.w0 w0Var = new com.tencent.mm.modelsimple.w0(2);
        w0Var.f67298f = 1;
        rg0.j1.d().g(w0Var);
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new wn(this, w0Var), false);
        this.f151334n = e4Var;
        e4Var.c(3000L, 3000L);
        this.f151330g = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.lbd), true, false, new xn(this, w0Var));
    }

    public final void c7() {
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_account_info");
        if (iconPreference == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsUI", "safedevicesate preference is null", null);
            return;
        }
        iconPreference.d0(8);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().c(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, 266257)) {
            iconPreference.i0(0);
        } else {
            iconPreference.i0(8);
        }
        if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VoiceprintEntry"), 0) == 1) {
            if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_DOT_SHOW_BOOLEAN, Boolean.FALSE)).booleanValue()) {
                iconPreference.g0(8);
                iconPreference.U = "";
                iconPreference.V = -1;
            } else if ((rg0.j1.u().d().q(40, 0) & 131072) == 0) {
                iconPreference.U = getString(R.string.wv);
                iconPreference.V = R.drawable.asx;
                iconPreference.g0(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "show voiceprint dot", null);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).notifyDataSetChanged();
        }
    }

    public final void d7() {
        dr.h0 h0VarB = rz0.p0.b();
        SwitchKeyValuePreference switchKeyValuePreference = (SwitchKeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_bind_mobile");
        if (switchKeyValuePreference != null) {
            dr.h0 h0Var = dr.h0.SUCC;
            dr.h0 h0Var2 = dr.h0.SUCC_UNLOAD;
            boolean z16 = h0VarB == h0Var || h0VarB == h0Var2;
            switchKeyValuePreference.L = z16;
            TextView textView = switchKeyValuePreference.K;
            if (textView != null) {
                Context context = switchKeyValuePreference.f186180d;
                if (z16) {
                    nh5.a.g(null, context != null);
                    textView.setTextColor(new com.tencent.mm.ui.tools.kb(context).f197228a[0]);
                } else {
                    textView.setTextColor(com.tencent.mm.ui.tools.kb.a(context));
                }
            }
            switchKeyValuePreference.O((h0VarB == h0Var || h0VarB == h0Var2) ? R.string.iwm : R.string.iwl);
        }
    }

    public final void e7() {
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_about_privacy");
        if (iconPreference != null) {
            if (((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PRIVATY_RED_DOT_WILL_SHOW_ID_INT, 0)).intValue() > ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PRIVATY_RED_DOT_DID_SHOW_ID_INT, 0)).intValue()) {
                iconPreference.i0(0);
            } else {
                iconPreference.i0(8);
            }
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_settings_personal_privacy_switcher, 1) == 0) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_permission_index", true);
        }
        boolean z16 = rg0.j1.b().d() == rg0.j.WeChat;
        boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_settings_personal_privacy_list_entry_switcher, 1) == 0;
        if (z16 || z17) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_privacy_personal_list", true);
        }
        boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_settings_privacy_third_party_list_entry_switcher, 1) == 0;
        if (z16 || z18) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_privacy_third_party_list", true);
        }
    }

    public final void f7() {
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_about_micromsg");
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zM1 = com.tencent.mm.sdk.platformtools.x8.m1(Boolean.valueOf(ke0.a.g().e(262145, 266243)), false);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB = ke0.a.g().b(262157, 266262);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB2 = ke0.a.g().b(262164, 266269);
        if (!zM1) {
            jc3.i.ga().k(normalIconNewTipPreference);
        }
        normalIconNewTipPreference.r0(this.f151329f);
        normalIconNewTipPreference.m0();
        boolean zJ = normalIconNewTipPreference.j(zM1 || zB || zB2);
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
        if (!zJ) {
            if (zM1) {
                normalIconNewTipPreference.g0(0);
                normalIconNewTipPreference.U = getString(R.string.wv);
                normalIconNewTipPreference.V = R.drawable.asx;
                normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NEW, true);
            } else if (zB) {
                normalIconNewTipPreference.i0(0);
                normalIconNewTipPreference.p(qVar, true);
            } else {
                ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
                SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
                kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
                if ((sharedPreferences.getInt("RedDotAboutWechatTab", 0) == 1) || zB2) {
                    normalIconNewTipPreference.i0(0);
                    normalIconNewTipPreference.p(qVar, true);
                } else {
                    normalIconNewTipPreference.i0(8);
                    normalIconNewTipPreference.U = "";
                    normalIconNewTipPreference.V = -1;
                    normalIconNewTipPreference.g0(8);
                }
            }
        }
        NormalIconNewTipPreference normalIconNewTipPreference2 = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_about_system");
        jc3.i.ga().k(normalIconNewTipPreference2);
        normalIconNewTipPreference2.r0(this.f151329f);
        normalIconNewTipPreference2.m0();
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB3 = ke0.a.g().b(262158, 266265);
        boolean zE = jc3.i.da().e(1);
        if (normalIconNewTipPreference2.j(zB3 || zE)) {
            return;
        }
        if (!zB3 && !zE) {
            normalIconNewTipPreference2.i0(8);
        } else {
            normalIconNewTipPreference2.i0(0);
            normalIconNewTipPreference2.p(qVar, true);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != rg0.j1.u().d() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsUI", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
            return;
        }
        if (4 == iO1) {
        }
        if (6 == iO1) {
            d7();
        } else if (64 == iO1) {
            c7();
        }
        if (obj == com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_STATE_BOOLEAN_SYNC) {
            g7();
        }
    }

    public final void g7() {
        IconSwitchKeyValuePreference iconSwitchKeyValuePreference = (IconSwitchKeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_teen_mode");
        if (iconSwitchKeyValuePreference == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsUI", "updateTeenMode Preference null", null);
            return;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        if (((l44.a0) bv4.n0.c(l44.a0.class)).wc()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_teen_mode", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "need hide teen-mode entrance", null);
            if (zIsTeenMode) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsUI", "already enable TeenMode, need to close it manually", null);
                ((l44.a0) bv4.n0.c(l44.a0.class)).R4();
                return;
            }
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_teen_mode", false);
        if (!zIsTeenMode) {
            iconSwitchKeyValuePreference.P("");
        } else if (((l44.a0) bv4.n0.c(l44.a0.class)).xc()) {
            iconSwitchKeyValuePreference.P(getString(R.string.ikb));
        } else {
            iconSwitchKeyValuePreference.P(getString(R.string.ikb));
        }
        iconSwitchKeyValuePreference.R1 = -1;
        iconSwitchKeyValuePreference.m0();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.c0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.izw);
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f151329f = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("settings_notification_preference").R(R.string.o7h);
        setBackBtn(new zn(this));
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        this.f151331h = i1Var;
        i1Var.f198461i = new ao(this);
        i1Var.p(new bo(this));
        this.f151331h.f198469q = new co(this);
        setToTop(new Cdo(this));
        d7();
        f7();
        e7();
        ButtonPreference buttonPreference = (ButtonPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_switch_account");
        buttonPreference.T = false;
        buttonPreference.W(getString(R.string.iyv), getContext().getResources().getColor(R.color.FG_0));
        ButtonPreference buttonPreference2 = (ButtonPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_logout");
        buttonPreference2.T = false;
        buttonPreference2.W(getString(R.string.is0), getContext().getResources().getColor(R.color.FG_0));
        jc3.i.ga().k((NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_account_info"));
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_dnd_mode_switch_new, 0) == 0) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_active_time", true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2) {
            if (intent == null) {
                return;
            }
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
            if (strB == null) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("CropImageMode", 1);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            intent2.putExtra("CropImage_OutputPath", com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s(), true, false));
            intent2.putExtra("CropImage_ImgPath", strB);
            ((com.tencent.mm.app.p7) hp3.g.b()).n(this, intent, intent2, py2.a.a(), 4, null);
            return;
        }
        if (i16 == 3) {
            j70.o oVar2 = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext2 = getApplicationContext();
            String strA2 = py2.a.a();
            ((i70.e) oVar2).getClass();
            String strB2 = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext2, intent, strA2);
            if (strB2 == null) {
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("CropImageMode", 1);
            intent3.putExtra("CropImage_OutputPath", strB2);
            intent3.putExtra("CropImage_ImgPath", strB2);
            ((com.tencent.mm.app.p7) hp3.g.b()).m(getContext(), intent3, 4);
            return;
        }
        if (i16 != 4) {
            if (i16 != 5) {
                super.onActivityResult(i16, i17, intent);
                return;
            } else {
                if (i17 == -1) {
                    Y6();
                    return;
                }
                return;
            }
        }
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("CropImage_OutputPath");
        if (stringExtra == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsUI", "crop picture failed", null);
            return;
        }
        rt.k0 k0Var = (rt.k0) bv4.n0.c(rt.k0.class);
        AppCompatActivity context = getContext();
        ((com.tencent.mm.feature.avatar.k0) k0Var).getClass();
        new com.tencent.mm.modelavatar.w0(context, stringExtra, false).b(1, null, true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!rg0.j1.b().m()) {
            finish();
            return;
        }
        if (getIntent().getBooleanExtra("jumptocare", false)) {
            S6();
        }
        initView();
        rg0.j1.u().d().a(this);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a.g().a(this.f151339s);
        if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VoiceprintEntry"), 0) == 1 && (rg0.j1.u().d().q(40, 0) & 131072) == 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_VOICEPRINT_MORE_TAB_DOT_SHOW_BOOLEAN, Boolean.FALSE);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "unset more tab dot", null);
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SettingsUI)).sd(this, qq1.a.Setting);
        ((b10.c0) bv4.n0.c(b10.c0.class)).getClass();
        mp3.e eVar = mp3.e.f306153a;
        if (!wp3.c.f394256i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationReporter", "reportSettingsMainPage isEnableReportSettingsNotification: false", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationReporter", "reportSettingsMainPage", null);
        Map map = mp3.e.f306154b;
        ((LinkedHashMap) map).clear();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        if (vVar != null) {
            ((kq1.a) vVar).qc(50236, "page_in", map, 33328);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (rg0.j1.a()) {
            rg0.j1.u().d().e(this);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().m(this.f151339s);
        }
        if (this.f151332i != null) {
            rg0.j1.d().s(281, this.f151332i);
        }
        if (this.f151336p != null) {
            rg0.j1.d().s(255, this.f151336p);
        }
        if (this.B != null) {
            rg0.j1.d().s(281, this.B);
        }
        g.f151584a.d(P6());
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (rg0.j1.a()) {
            rg0.j1.e().f(new yn(this));
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().q("plugin");
        g.f151584a.d(P6());
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", str + " item has been clicked!", null);
        if ("settings_welab".equals(str)) {
            a7(true);
            if (com.tencent.mm.sdk.platformtools.x8.K0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_settings_plugin_params, "", true))) {
                Intent intent = new Intent();
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add("labs_browse");
                intent.putStringArrayListExtra("key_exclude_apps", arrayList);
                ((el4.q) ((fl4.x) bv4.n0.c(fl4.x.class))).fa(this, intent);
            } else {
                try {
                    String strB = yp3.s0.f438391a.b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "openLiteApp query:%s", strB);
                    ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).Fa(this, strB);
                    ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                    jc3.i.ga().a(48);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsUI", e16, "openLiteApp ", new Object[0]);
                }
            }
            jc3.i.ga().a(34);
            return true;
        }
        if ("settings_personnal_info".equals(str)) {
            R6();
            return true;
        }
        if ("settings_account_info".equals(str)) {
            if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VoiceprintEntry"), 0) == 1 && (rg0.j1.u().d().q(40, 0) & 131072) == 0) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_DOT_SHOW_BOOLEAN, Boolean.FALSE);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "unset setting account info dot show", null);
            }
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().i(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, 266257);
            jc3.i.ga().a(51);
            startActivity(SettingsAccountInfoUI.class);
            return true;
        }
        if ("settings_teen_mode".equals(str)) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).K2(this);
            return true;
        }
        if ("settings_care_mode".equals(str)) {
            S6();
            return true;
        }
        if ("settings_account".equals(str)) {
            R6();
            return true;
        }
        if (str.equals("settings_bind_mobile")) {
            Intent intent2 = new Intent(this, (Class<?>) BindMContactIntroUI.class);
            intent2.putExtra("key_upload_scene", 4);
            MMWizardActivity.O6(this, intent2);
            return true;
        }
        if (str.equals("settings_about_privacy")) {
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PRIVATY_RED_DOT_WILL_SHOW_ID_INT, 0)).intValue();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_PRIVATY_RED_DOT_DID_SHOW_ID_INT;
            if (iIntValue > ((Integer) r2VarD.m(y2Var, 0)).intValue()) {
                rg0.j1.u().d().x(y2Var, Integer.valueOf(iIntValue));
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(21529, String.format("%s,%s", Long.valueOf(System.currentTimeMillis()), 4));
            Intent intent3 = new Intent(this, (Class<?>) SettingsPrivacyUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetPrivacy", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetPrivacy", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_about_system")) {
            jc3.i.ga().a(31);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262158, 266265);
            Intent intent4 = new Intent(this, (Class<?>) SettingsAboutSystemUI.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent4);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetSystem", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetSystem", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_about_micromsg")) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262145, 266243);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262157, 266262);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262164, 266269);
            jc3.i.ga().a(38);
            AppCompatActivity context = getContext();
            Intent intent5 = new Intent(this, (Class<?>) SettingsAboutMicroMsgUI.class);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent5);
            Collections.reverse(arrayList4);
            ie0.a.d(context, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetMicroMsg", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList4.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetMicroMsg", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Updater.PluginUpdater", "clickAboutWechatRedDot", null);
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
            sharedPreferences.edit().putInt("RedDotAboutWechatTab", 0).putInt("RedDotSettingTab", 0).putInt("RedDotBottomTab", 0).apply();
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new xm(this), 100L);
            return true;
        }
        if (str.equals("settings_about_device")) {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = "wxd930c3b7cf7c92e6";
            w0Var.f275960f = "pages/device-list/device-list.html";
            w0Var.f275956d = 0;
            w0Var.f275954c = 0;
            w0Var.f275967k = 1112;
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(getContext(), w0Var);
            return true;
        }
        if (str.equals("settings_logout")) {
            if (cv0.c.i()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "oversea user logout", null);
                tw4.e1.J(getContext(), true, getResources().getString(R.string.is5), "", getResources().getString(R.string.is0), getString(R.string.sg), new kn(this), null);
            } else {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(11545, 8);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_LogoutCloseEntrance", null);
                nt0.wb wbVar = nt0.wb.f314525c;
                if (((HashSet) wbVar.e()).size() > 1) {
                    g0Var.c(14978, 1, 10, wbVar.g(), wbVar.f(), vn.w0.k());
                } else {
                    g0Var.c(14978, 0, 10, wbVar.g(), wbVar.f(), vn.w0.k());
                }
                this.f151331h.u();
            }
            return true;
        }
        if (str.equals("settings_exit")) {
            T6();
            return true;
        }
        if (str.equals("settings_logout_option")) {
            U6();
            return true;
        }
        if (str.equals("settings_notification_preference")) {
            Intent intent6 = new Intent(this, (Class<?>) SettingsNotificationUI.class);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(intent6);
            Collections.reverse(arrayList5);
            ie0.a.d(this, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetNotification", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList5.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "goToSetNotification", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_chatting")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).notifyDataSetChanged();
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).notifyDataSetChanged();
            startActivity(SettingsChattingUI.class);
            return true;
        }
        if (str.equals("settings_active_time")) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11351, 1, 0);
            startActivity(SettingsActiveTimeUI.class);
            return true;
        }
        if (str.equals("settings_feedback")) {
            if (nt0.b2.X()) {
                String string = (com.tencent.mm.sdk.platformtools.a0.f181956k || !(com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW"))) ? getString(R.string.l8h) : getString(R.string.l8g);
                Intent intent7 = new Intent();
                intent7.putExtra("showShare", false);
                intent7.putExtra("rawUrl", string);
                intent7.putExtra("show_feedback", false);
                intent7.putExtra("KShowFixToolsBtn", true);
                oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent7, null);
            } else {
                com.tencent.mm.app.n6.b();
                String string2 = getString(R.string.la4);
                Intent intent8 = new Intent();
                intent8.putExtra("showShare", false);
                intent8.putExtra("rawUrl", string2);
                intent8.putExtra("show_feedback", false);
                intent8.putExtra("KShowFixToolsBtn", true);
                oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent8, null);
            }
        } else {
            if (!str.equals("settings_switch_account")) {
                if (str.equals("settings_permission_index")) {
                    Intent intent9 = new Intent(this, (Class<?>) SettingsPermissionIndexUI.class);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(intent9);
                    Collections.reverse(arrayList6);
                    ie0.a.d(this, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList6.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return true;
                }
                if (!str.equals("settings_privacy_personal_list")) {
                    if (!str.equals("settings_privacy_third_party_list")) {
                        return false;
                    }
                    String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_settings_privacy_third_party_list_url, "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=datalist/shared", true);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strFa)) {
                        Intent intent10 = new Intent();
                        intent10.putExtra("showShare", false);
                        intent10.putExtra("rawUrl", strFa);
                        intent10.putExtra("show_feedback", false);
                        intent10.putExtra("show_bottom", false);
                        intent10.putExtra("needRedirect", false);
                        intent10.putExtra("neverGetA8Key", false);
                        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent10, null);
                    }
                    return true;
                }
                if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc("wxalite1af500fa066e5b60505c414cd42cacbc")) {
                    Bundle bundle = new Bundle();
                    bundle.putString("appId", "wxalite1af500fa066e5b60505c414cd42cacbc");
                    bundle.putString("query", "{\"t\":\"datalist/personal\"}");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "open liteapp:wxalite1af500fa066e5b60505c414cd42cacbc,page:", null);
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(getContext(), bundle, true, false, new wm(this));
                } else {
                    String strFa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_settings_personal_privacy_list_url, "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=datalist/personal", true);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strFa2)) {
                        LinkedList user_data_list = com.tencent.mm.plugin.report.service.c1.f148820a.d().f415139d;
                        kotlin.jvm.internal.o.f(user_data_list, "user_data_list");
                        new sl3.g(user_data_list).j().s(com.tencent.mm.plugin.report.service.x0.f148995a);
                        Intent intent11 = new Intent();
                        intent11.putExtra("showShare", false);
                        intent11.putExtra("rawUrl", strFa2);
                        intent11.putExtra("show_feedback", false);
                        intent11.putExtra("show_bottom", false);
                        intent11.putExtra("needRedirect", false);
                        intent11.putExtra("neverGetA8Key", false);
                        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent11, null);
                    }
                }
                return true;
            }
            nt0.wb wbVar2 = nt0.wb.f314525c;
            if (((HashSet) wbVar2.e()).size() > 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 1, 6, wbVar2.g(), wbVar2.f(), vn.w0.k());
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 0, 6, wbVar2.g(), wbVar2.f(), vn.w0.k());
            }
            String str2 = (String) rg0.j1.u().d().l(6, null);
            if (nt0.w1.s().startsWith("wxid") && com.tencent.mm.sdk.platformtools.x8.K0(nt0.w1.d()) && com.tencent.mm.sdk.platformtools.x8.K0(str2) && !nt0.w1.y() && ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0) {
                W6();
                return true;
            }
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0 && nt0.w1.u() && com.tencent.mm.sdk.platformtools.x8.K0(nt0.w1.d()) && com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                V6();
            } else {
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_SETTING_SWITCH_ACCOUNT_FIRST_CLICK_BOOLEAN_SYNC;
                if (r2VarD2.o(y2Var2, true)) {
                    rg0.j1.u().d().x(y2Var2, Boolean.FALSE);
                    tw4.e1.D(this, getString(R.string.iyx), getString(R.string.iyy), getString(R.string.vj), false, new eo(this));
                } else {
                    X6();
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        PersonalPreference personalPreference = (PersonalPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_account");
        if (personalPreference != null) {
            String strS = nt0.w1.s();
            personalPreference.L = -1;
            personalPreference.M = strS;
            if (personalPreference.K != null) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(personalPreference.K, personalPreference.M);
            }
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_settings_device_entry, 0) != 1) {
            ExDeviceSettingShowEvent exDeviceSettingShowEvent = new ExDeviceSettingShowEvent();
            exDeviceSettingShowEvent.e();
            if (!exDeviceSettingShowEvent.f51516g.f212686a) {
                ((com.tencent.mm.ui.base.preference.h0) this.f151329f).v(((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_about_device"));
            }
        }
        c7();
        g7();
        d7();
        f7();
        e7();
        if (com.tencent.mm.sdk.platformtools.i9.MeSetPlugin.h() || nt0.b2.X()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_welab", true);
        } else {
            if (!com.tencent.mm.sdk.platformtools.a0.c()) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_settings_plugin_params, "", true))) {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia("wxalitebf3a88de4da873052ba340892dc97559", null);
                }
            }
            NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_welab");
            jc3.i.ga().k(normalIconNewTipPreference);
            normalIconNewTipPreference.r0(this.f151329f);
            normalIconNewTipPreference.m0();
            el4.q qVar = (el4.q) ((fl4.x) bv4.n0.c(fl4.x.class));
            boolean zDa = qVar.da();
            boolean z16 = !qVar.da();
            boolean zAa = qVar.aa();
            boolean zJ = normalIconNewTipPreference.j(zDa || (z16 && zAa));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "updateWeLab :%s %s %s %s", Boolean.valueOf(zJ), Boolean.valueOf(zDa), Boolean.valueOf(z16), Boolean.valueOf(zAa));
            if (!zJ) {
                com.tencent.mm.plugin.newtips.model.q qVar2 = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
                if (zDa) {
                    normalIconNewTipPreference.g0(0);
                    normalIconNewTipPreference.U = getString(R.string.wv);
                    normalIconNewTipPreference.V = R.drawable.asx;
                    normalIconNewTipPreference.p(qVar2, true);
                } else {
                    normalIconNewTipPreference.g0(8);
                }
                if (!z16) {
                    normalIconNewTipPreference.X = 8;
                    normalIconNewTipPreference.L1 = -1;
                } else if (zAa) {
                    normalIconNewTipPreference.X = 0;
                    normalIconNewTipPreference.L1 = R.drawable.b8i;
                    normalIconNewTipPreference.p(qVar2, true);
                } else {
                    normalIconNewTipPreference.X = 0;
                    normalIconNewTipPreference.L1 = R.raw.welab_icon_grey;
                }
                normalIconNewTipPreference.X1 = new SettingsUI$$a(normalIconNewTipPreference);
                com.tencent.mm.plugin.newtips.model.q qVar3 = (com.tencent.mm.plugin.newtips.model.q) jc3.i.ga().c(new nc3.c(34)).first;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "updateWeLab: getShouldShowType type:%s", qVar3);
                if (qVar3 == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NONE) {
                    String strC = yp3.o0.c();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                        normalIconNewTipPreference.D = true;
                        normalIconNewTipPreference.E = TextUtils.TruncateAt.END;
                        normalIconNewTipPreference.P(strC);
                    }
                }
            }
        }
        if (js4.d.d()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_care_mode", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f151329f).m("settings_care_mode", false);
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151329f).h("settings_care_mode");
            if (js4.d.b()) {
                preferenceH.P(getString(R.string.ikb));
            }
        }
        super.onResume();
        if (!this.f151337q) {
            this.f151337q = true;
            com.tencent.mm.sdk.platformtools.x3.h(new vn(this));
        }
        if (!this.f151338r) {
            this.f151338r = true;
            a7(false);
        }
        g.f151584a.c(P6());
    }
}
